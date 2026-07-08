package com.glowrise.documentservice.dto;


import com.glowrise.documentservice.model.DocumentStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class DocumentDTO {
    private String id;
    private String originalFileName;
    private String storageProvider;
    private String storagePath;
    private Long fileSize;
    private String ContentType;
    @Enumerated(EnumType.STRING)
    private DocumentStatus status;
    private LocalDateTime uploadedAt;
    private LocalDateTime processedAt;
}
