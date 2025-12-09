package com.example.mapstructexample2025v2.services;

import com.example.mapstructexample2025v2.dtos.NewsDto;

import java.util.List;

public interface NewsService {
    NewsDto createNews(NewsDto newsDto);
    NewsDto updateNews(Long id, NewsDto newsDto);
    void deleteNews(long id);
    List<NewsDto> getAllNews();
    NewsDto getNewsById(Long id);
}
