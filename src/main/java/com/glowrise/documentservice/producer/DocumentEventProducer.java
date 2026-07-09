package com.glowrise.documentservice.producer;

import com.glowrise.documentservice.model.DocumentChunkCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class DocumentEventProducer {

    private final KafkaTemplate<String, DocumentChunkCreatedEvent> kafkaTemplate;

    private static final String TOPIC = "document.chunk.created";

    public DocumentEventProducer(KafkaTemplate<String, DocumentChunkCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishDocumentChunkCreated(String documentId, String fileName) {
        DocumentChunkCreatedEvent event =
                new DocumentChunkCreatedEvent(documentId, fileName, "CHUNKS_CREATED");

        kafkaTemplate.send(TOPIC, String.valueOf(documentId), event);
    }
}
