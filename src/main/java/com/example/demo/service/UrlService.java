package com.example.demo.service;

import com.example.demo.model.UrlMapping;
import com.example.demo.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;

    public String shortenUrl(String originalUrl) {
        String shortCode = UUID.randomUUID().toString().substring(0, 6);

        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(originalUrl);
        mapping.setShortCode(shortCode);

        repository.save(mapping);
        return shortCode;
    }


    public String getOriginalUrl(String shortCode) {
        UrlMapping mapping = repository.findByShortCode(shortCode)
            .orElseThrow(() -> new RuntimeException("URL not found"));

    mapping.setClickCount(mapping.getClickCount() + 1);
    repository.save(mapping);

    return mapping.getOriginalUrl();
    }

    
}