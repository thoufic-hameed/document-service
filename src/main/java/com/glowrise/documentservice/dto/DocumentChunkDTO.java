package com.glowrise.documentservice.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DocumentChunkDTO {
    private String id;
    private String documentId;
    private Integer chunkIndex;
    private Integer pageNumber;
    private String content;
    private Integer characterCount;
}

