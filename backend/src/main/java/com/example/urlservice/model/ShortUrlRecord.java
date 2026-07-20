package com.example.urlservice.model;

public class ShortUrlRecord {
    private final String shortCode;
    private final String originalUrl;

    public ShortUrlRecord(String shortCode, String originalUrl) {
        this.shortCode = shortCode;
        this.originalUrl = originalUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }
}
