    /*
        private String id;
    private String originalFileName;
    private String storageProvider;
    private String storagePath;
    private Long fileSize;
    private String ContentType;
    @Enumerated(EnumType.STRING)
    private DocumentStatus status;
    private LocalDateTime uploadedAt;
    private LocalDateTime uploadedAt;

     */
package com.glowrise.documentservice.interfaces;

import com.glowrise.documentservice.dto.DocumentDTO;
import com.glowrise.documentservice.dto.DocumentChunkDTO;
import com.glowrise.documentservice.model.Document;
import com.glowrise.documentservice.model.DocumentChunk;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DocumentMapper {
    // MapStruct will be a Spring bean when componentModel = "spring".
    // If field names match, it maps automatically.
    DocumentDTO modelToDto(Document documentModel);

    DocumentChunkDTO modelToDto(DocumentChunk documentChunk);
}
