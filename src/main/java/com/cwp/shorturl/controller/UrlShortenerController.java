package com.cwp.shorturl.controller;

import com.cwp.shorturl.entity.UrlRequest;
import com.cwp.shorturl.entity.UrlResponse;
import com.cwp.shorturl.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UrlShortenerController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/v1/shorten")
    public ResponseEntity<UrlResponse> shortenUrl(@RequestBody UrlRequest request) {
        return urlService.generateShortUrl(request.getOriginalUrl());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String id) {
        String originalUrl = urlService.redirectToOriginalUrl(id);
        if (originalUrl != null) {
           return ResponseEntity.status(302).header("Location", originalUrl).build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
