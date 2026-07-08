package com.glowrise.documentservice.repository;

import com.glowrise.documentservice.model.DocumentChunk;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentChunkRepository extends JpaRepository<DocumentChunk, String> {
    List<DocumentChunk> findByDocumentId(@NotEmpty String docId);

    @Modifying
    @Query("DELETE FROM DocumentChunk WHERE documentId = :id")
    int deleteAllByDocumentId(@Param("id") String id);
}
