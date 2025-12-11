package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.domain.News;
import com.ais.saleportal.dto.request.NewsRequestDTO;
import com.ais.saleportal.dto.response.NewsResponseDTO;
import com.ais.saleportal.service.endservice.NewsService;
import com.ais.saleportal.service.manager.NewsManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsManagement newsManagement;

    private final NewsResponseDTOMapper newsResponseDTOMapper;

    public Try<NewsResponseDTO> insertNews(NewsRequestDTO dto) {
        return newsManagement.insertNews(dto)
                .map(newsResponseDTOMapper::toDTO);
    }

    public Try<NewsResponseDTO> updateNews(NewsRequestDTO dto) {
        return newsManagement.updateNews(dto)
                .map(newsResponseDTOMapper::toDTO);
    }

    public List<NewsResponseDTO> listNews(String type, Date fromDate, Date toDate) {
        return newsManagement.listNews(type, fromDate, toDate)
                .map(newsResponseDTOMapper::toDTO);
    }

    public Option<NewsResponseDTO> detailNews(Long id) {
        return newsManagement.detailNews(id)
                .map(newsResponseDTOMapper::toDTO);
    }

    public Try<Boolean> setEnabledNews(Long id, Boolean isEnabled) {
        return newsManagement.setEnabledNews(id, isEnabled);
    }

    public Try<Boolean> deleteNews(Long id) {
        return newsManagement.deleteNews(id);
    }

    @Mapper(componentModel = "spring")
    public static abstract class NewsResponseDTOMapper {

        public abstract NewsResponseDTO toDTO(News news);

    }
}
