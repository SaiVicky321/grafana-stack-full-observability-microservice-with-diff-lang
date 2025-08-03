package com.example.bffjava.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api")
public class BookController {
    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    @GetMapping("/books")
    public Object getBooks(@RequestParam String q) {
        logger.info("Received query for books with q={}", q);
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://backend-python:5000/books?q=" + q;
        Object result = restTemplate.getForObject(url, Object.class);
        logger.info("Returning result: {}", result);
        return result;
    }
}
