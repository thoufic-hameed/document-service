package com.glowrise.documentservice.service;

import com.glowrise.documentservice.model.Document;
import com.glowrise.documentservice.model.DocumentChunk;
import com.glowrise.documentservice.producer.DocumentEventProducer;
import com.glowrise.documentservice.record.PageText;
import com.glowrise.documentservice.repository.DocumentRepository;
import jakarta.validation.constraints.NotEmpty;
import com.glowrise.documentservice.exception.DocumentNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentUploadService documentUploadService;
    private final DocumentExtractionService documentExtractionService;
    private final DocumentChunkService documentChunkService;
    private final DocumentRepository documentRepository;
    private final DocumentEventProducer documentEventProducer;

    public DocumentService(DocumentUploadService documentUploadService, DocumentExtractionService documentExtractionService, DocumentChunkService documentChunkService, DocumentRepository documentRepository,  DocumentEventProducer documentEventProducer) {
        this.documentUploadService = documentUploadService;
        this.documentExtractionService = documentExtractionService;
        this.documentChunkService = documentChunkService;
        this.documentRepository = documentRepository;
        this.documentEventProducer = documentEventProducer;
    }

    public String processDocument(MultipartFile doc) {
        String documentId = documentUploadService.uploadDocument(doc);
        List<PageText> pt = documentExtractionService.extractPDFChunk(doc);
        if ( documentChunkService.createAndStoreChunks(documentId,pt) > 0 ) {
            documentEventProducer.publishDocumentChunkCreated(documentId, doc.getOriginalFilename());
        }
        return documentId;
    }

    public Document getDocumentById(@NotEmpty String docId) {

        return documentRepository.findById(docId)
                .orElseThrow(() -> new DocumentNotFoundException("Document not found for id: " + docId));
    }

    public List<DocumentChunk> getDocumentChunksById(@NotEmpty String docId) {
        return documentChunkService.getDocumentChunksById(docId);
    }

    @Transactional
    public String deletedDocument(String docId) throws Exception {
        if (documentChunkService.deleteDocumentChunks(docId) > 0 &&
            documentUploadService.deleteDocument(docId) > 0) {
            return "Document with " + docId + " has been deleted successfully" ;
        } else {
            throw new Exception("Exception happened while deleting the chunks for id" + docId);
        }
    }
}
