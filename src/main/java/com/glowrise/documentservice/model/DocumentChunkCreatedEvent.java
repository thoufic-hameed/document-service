package com.glowrise.documentservice.model;

public record DocumentChunkCreatedEvent(
        String documentId,
        String fileName,
        String status
) {}
