package com.example.urlservice.controller;

import java.net.URI;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlservice.model.ShortUrlRecord;
import com.example.urlservice.service.UrlShorteningService;

@RestController
public class RootRedirectController {
    private static final Logger logger = LoggerFactory.getLogger(RootRedirectController.class);
    private final UrlShorteningService service;

    public RootRedirectController(UrlShorteningService service) {
        this.service = service;
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirectShortUrl(@PathVariable String shortCode) {
        logger.info("Root redirect request received for shortCode={}", shortCode);
        Optional<ShortUrlRecord> record = service.resolve(shortCode);
        if (record.isPresent()) {
            logger.info("Redirecting root shortCode={} to original URL={}", shortCode, record.get().getOriginalUrl());
            return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(record.get().getOriginalUrl()))
                .build();
        }
        logger.warn("Root short code not found: {}", shortCode);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
