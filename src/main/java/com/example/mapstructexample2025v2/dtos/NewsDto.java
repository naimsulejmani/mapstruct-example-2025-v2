package com.example.mapstructexample2025v2.dtos;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NewsDto {
    private Long id;
    private String title;
    private String content;
    private String author;
    private String category;
    private LocalDateTime publishedAt;
}
