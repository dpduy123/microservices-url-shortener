package com.example.urlservice.service;

import com.example.urlservice.dto.ShortenUrlRequest;
import com.example.urlservice.dto.ShortenUrlResponse;
import com.example.urlservice.model.ShortUrlRecord;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class UrlShorteningService {
    private final Map<String, ShortUrlRecord> store = new ConcurrentHashMap<>();
    private final AtomicInteger counter = new AtomicInteger(1000);

    public ShortenUrlResponse shorten(ShortenUrlRequest request) {
        String code = Integer.toHexString(counter.getAndIncrement());
        String shortUrl = "http://localhost:8080/" + code;
        store.put(code, new ShortUrlRecord(code, request.getOriginalUrl()));
        return new ShortenUrlResponse(shortUrl);
    }

    public Optional<ShortUrlRecord> resolve(String shortCode) {
        return Optional.ofNullable(store.get(shortCode));
    }
}
