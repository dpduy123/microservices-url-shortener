package com.example.urlservice.controller;

import java.net.URI;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlservice.dto.ShortenUrlRequest;
import com.example.urlservice.dto.ShortenUrlResponse;
import com.example.urlservice.model.ShortUrlRecord;
import com.example.urlservice.service.UrlShorteningService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/urls")
@CrossOrigin(origins = "*")
public class UrlController {
    private static final Logger logger = LoggerFactory.getLogger(UrlController.class);
    private final UrlShorteningService service;

    public UrlController(UrlShorteningService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        logger.info("Health check requested");
        return ResponseEntity.ok("URL service is running");
    }

    @PostMapping("/shorten")
    public ResponseEntity<ShortenUrlResponse> shorten(@Valid @RequestBody ShortenUrlRequest request) {
        logger.info("Shorten request received for URL={}", request.getOriginalUrl());
        ShortenUrlResponse response = service.shorten(request);
        logger.info("Short URL created: {}", response.getShortUrl());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> resolve(@PathVariable String shortCode) {
        logger.info("Resolve request received for shortCode={}", shortCode);
        Optional<ShortUrlRecord> record = service.resolve(shortCode);
        if (record.isPresent()) {
            logger.info("Redirecting shortCode={} to URL={}", shortCode, record.get().getOriginalUrl());
            return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(record.get().getOriginalUrl())).build();
        }
        logger.warn("Short code not found: {}", shortCode);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
