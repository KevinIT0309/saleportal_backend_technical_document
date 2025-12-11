package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.News;
import com.ais.saleportal.dto.request.NewsRequestDTO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;

import java.util.Date;

public interface NewsManagement {

    Try<News> insertNews(NewsRequestDTO dto);

    Try<News> updateNews(NewsRequestDTO dto);

    List<News> listNews(String type, Date fromDate, Date toDate);

    Option<News> detailNews(Long id);

    Try<Boolean> setEnabledNews(Long id, Boolean isEnabled);

    Try<Boolean> deleteNews(Long id);
}
