package com.glowrise.documentservice.service;

import com.glowrise.documentservice.model.DocumentChunk;
import com.glowrise.documentservice.record.PageText;
import com.glowrise.documentservice.repository.DocumentChunkRepository;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DocumentChunkService {

    private final DocumentChunkRepository documentChunkRepository;
    private static final int CHUNK_SIZE = 1000;
    private static final int OVERLAP_SIZE = 150;

    public DocumentChunkService(DocumentChunkRepository documentChunkRepository) {
        this.documentChunkRepository = documentChunkRepository;
    }

    public int createAndStoreChunks(String documentId, List<PageText> pages) {

        List<DocumentChunk> chunks = createChunks(documentId, pages);
        return documentChunkRepository.saveAll(chunks).size();
    }

    private List<DocumentChunk> createChunks( String documentID, List<PageText> pages) {
        List<DocumentChunk> chunks = new ArrayList<>();
        int chunkIndex = 0;

        for (PageText page : pages) {
            String text = cleanText(page.text());

            int start = 0;

            while (start < text.length()) {
                int end = Math.min(start + CHUNK_SIZE, text.length());

                String chunkText = text.substring(start, end);

                DocumentChunk chunk = new DocumentChunk();
                chunk.setDocumentId(documentID);
                chunk.setChunkIndex(chunkIndex++);
                chunk.setPageNumber(page.pageNumber());
                chunk.setContent(chunkText);
                chunk.setCharacterCount(chunkText.length());

                chunks.add(chunk);

                if (end == text.length()) {
                    break;
                }

                start = end - OVERLAP_SIZE;
            }
        }

        return chunks;
    }

    private String cleanText(String text) {
        if (text == null) {
            return "";
        }

        return text
                .replaceAll("\\s+", " ")
                .trim();
    }

    public List<DocumentChunk> getDocumentChunksById(@NotEmpty String docId) {
        try {
            return documentChunkRepository.findByDocumentId(docId);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while fetching document chunks for ID: " + docId, e);
        }
    }

    public int deleteDocumentChunks(String docId) {
        return documentChunkRepository.deleteAllByDocumentId(docId);
    }
}
