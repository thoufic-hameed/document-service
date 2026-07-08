package com.glowrise.documentservice.interfaces;

public interface DocumentStorageClient {
    String upload(String fileName, byte[] content, String contentType);

    byte[] download(String storagePath);

    boolean delete(String storagePath);
}
