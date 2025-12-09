package com.example.mapstructexample2025v2.services.impls;

import com.example.mapstructexample2025v2.dtos.NewsDto;
import com.example.mapstructexample2025v2.mappers.NewsMapper;
import com.example.mapstructexample2025v2.repositories.NewsRepository;
import com.example.mapstructexample2025v2.services.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {
    private final NewsRepository repository;
    private final NewsMapper mapper;

    public NewsServiceImpl(NewsRepository repository, NewsMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public NewsDto createNews(NewsDto newsDto) {
        return null;
    }

    @Override
    public NewsDto updateNews(Long id, NewsDto newsDto) {
        return null;
    }

    @Override
    public void deleteNews(long id) {

    }

    @Override
    public List<NewsDto> getAllNews() {
        return List.of();
    }

    @Override
    public NewsDto getNewsById(Long id) {
        return null;
    }
}
