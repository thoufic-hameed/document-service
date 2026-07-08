package com.glowrise.documentservice.service;

import com.glowrise.documentservice.interfaces.DocumentStorageClient;
import com.glowrise.documentservice.model.Document;
import com.glowrise.documentservice.model.DocumentStatus;
import com.glowrise.documentservice.repository.DocumentRepository;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
public class DocumentUploadService {
    private final DocumentRepository documentRepository;
    private final DocumentStorageClient blobStorageClient;

    public DocumentUploadService(DocumentRepository documentRepository, DocumentStorageClient blobStorageClient) {
        this.documentRepository = documentRepository;
        this.blobStorageClient = blobStorageClient;
    }

    public String uploadDocument(@NotEmpty MultipartFile doc)  {
        String storagePath;
        validateDocument(doc);
        Document document = new Document();
        document.setOriginalFileName(doc.getOriginalFilename());
        document.setContentType(doc.getContentType());
        document.setFileSize(doc.getSize());
        document.setStatus(DocumentStatus.UPLOADED);
        document.setUploadedAt(LocalDateTime.now());
        Document savedDoc = documentRepository.save(document);

        try {
             storagePath = blobStorageClient.upload(
                    savedDoc.getOriginalFileName(),
                    doc.getBytes(),
                    savedDoc.getContentType()
            );
        } catch (Exception e) {
            document.setStatus(DocumentStatus.FAILED);
            documentRepository.save(document);
            throw new RuntimeException("Document upload failed", e);
            }

        document.setStoragePath(storagePath);
        document.setStorageProvider("Minoio");
        document.setStatus(DocumentStatus.STORED);
        documentRepository.save(document);
        return savedDoc.getId();
    }

    public Document getDocumentById(String docId) {

        return documentRepository.getReferenceById(docId);
    }

    private void validateDocument(MultipartFile file) {
        if (file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }
        if (!"application/pdf".equals(file.getContentType())) {
            throw new RuntimeException("Only PDF files are allowed");
        }

    }

    public int deleteDocument(String docId) throws Exception {
        if(blobStorageClient.delete(getDocumentById(docId).getStoragePath())) {
              return documentRepository.deleteDocumentById(docId);
            } else {
                throw new Exception("Exception happened while deleting the id" + docId);
            }
        //registered mobile number and email address for business account
    }
}
