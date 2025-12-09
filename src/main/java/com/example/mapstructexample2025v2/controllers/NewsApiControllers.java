package com.example.mapstructexample2025v2.controllers;

import com.example.mapstructexample2025v2.dtos.NewsDto;
import com.example.mapstructexample2025v2.services.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
public class NewsApiControllers {
    private final NewsService service;

    @GetMapping
    public List<NewsDto> getAllNews() {
        return service.getAllNews();
    }
}
