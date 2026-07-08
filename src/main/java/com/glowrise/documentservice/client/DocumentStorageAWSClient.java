package com.glowrise.documentservice.client;

import com.glowrise.documentservice.interfaces.DocumentStorageClient;
import io.minio.MinioClient;
import io.minio.ObjectWriteResponse;
import io.minio.PutObjectArgs;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;

@Service
public class DocumentStorageAWSClient implements DocumentStorageClient {


    private final MinioClient minioClient;

    public DocumentStorageAWSClient(MinioClient minioClient) {
        this.minioClient = minioClient;
    }

    @Override
    public String upload(String fileName, byte[] content, String contentType) {

        ObjectWriteResponse response = null;
        try (ByteArrayInputStream inputStream = new ByteArrayInputStream(content)) {

             response  = minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket("local-dev-bucket")
                            .object(fileName)
                            // Stream, explicit size, and -1 for part size tells MinIO to upload efficiently
                            .stream(inputStream, (long) content.length, Long.valueOf(-1))
                            .contentType(contentType)
                            .build()
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to upload byte array to MinIO", e);
        }
        return String.format("s3://%s/%s", response.bucket(), response.object());
    }

    @Override
    public byte[] download(String storagePath) {
        return new byte[0];
    }

    @Override
    public boolean delete(String storagePath) {

        return false;
    }
}
