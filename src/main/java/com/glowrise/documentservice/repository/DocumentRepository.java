package com.glowrise.documentservice.repository;

import com.glowrise.documentservice.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Document, String> {

    @Modifying
    @Query("DELETE FROM Document WHERE id = :id")
    int deleteDocumentById(@Param("id") String id);
}
