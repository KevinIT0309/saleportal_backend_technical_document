package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.request.NewsRequestDTO;
import com.ais.saleportal.dto.response.NewsResponseDTO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;

import java.util.Date;

public interface NewsService {

    Try<NewsResponseDTO> insertNews(NewsRequestDTO dto);

    Try<NewsResponseDTO> updateNews(NewsRequestDTO dto);

    List<NewsResponseDTO> listNews(String type, Date fromDate, Date toDate);

    Option<NewsResponseDTO> detailNews(Long id);

    Try<Boolean> setEnabledNews(Long id, Boolean isEnabled);

    Try<Boolean> deleteNews(Long id);

}
