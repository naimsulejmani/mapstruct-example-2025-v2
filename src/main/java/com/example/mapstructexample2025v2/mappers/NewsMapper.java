package com.example.mapstructexample2025v2.mappers;

import com.example.mapstructexample2025v2.dtos.NewsDto;
import com.example.mapstructexample2025v2.entities.NewsEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Primary
//@Component
@Mapper(componentModel = "spring")
public interface NewsMapper extends BaseMapper<NewsEntity, NewsDto> {
//    NewsMapper INSTANCE = Mappers.getMapper(NewsMapper.class);
}
