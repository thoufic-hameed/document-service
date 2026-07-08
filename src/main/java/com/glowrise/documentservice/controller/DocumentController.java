package com.glowrise.documentservice.controller;


import com.glowrise.documentservice.model.Document;
import com.glowrise.documentservice.dto.DocumentDTO;
import com.glowrise.documentservice.interfaces.DocumentMapper;
import org.springframework.http.ResponseEntity;
import com.glowrise.documentservice.model.DocumentChunk;
import com.glowrise.documentservice.dto.DocumentChunkDTO;
import com.glowrise.documentservice.service.DocumentService;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/document")
public class DocumentController {

    private final DocumentService documentService;
    private final DocumentMapper documentMapper;

    public DocumentController(DocumentService documentService, DocumentMapper documentMapper) {
        this.documentService = documentService;
        this.documentMapper = documentMapper;
    }

    @PostMapping("/upload")
    public String uploadDocument(@RequestParam("file") MultipartFile file) {
        return documentService.processDocument(file);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentDTO> getDoc(@PathVariable("id") @NotEmpty String docId) {
        Document document = documentService.getDocumentById(docId);
        DocumentDTO dto = documentMapper.modelToDto(document);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}/chunks")
    public ResponseEntity<List<DocumentChunkDTO>> retrieveDocumentChunks(@PathVariable("id") @NotEmpty String docId) {
        List<DocumentChunk> chunks = documentService.getDocumentChunksById(docId);
        List<DocumentChunkDTO> dtos = chunks.stream()
                .map(documentMapper::modelToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDocument(@PathVariable("id") @NotEmpty String docId) throws Exception {
        String res = documentService.deletedDocument(docId);
        return ResponseEntity.ok(res);
    }

}
