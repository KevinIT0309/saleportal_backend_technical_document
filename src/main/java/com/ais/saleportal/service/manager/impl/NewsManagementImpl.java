package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.domain.News;
import com.ais.saleportal.domain.enumeration.NewsType;
import com.ais.saleportal.domain.enumeration.ObjectType;
import com.ais.saleportal.dto.request.NewsRequestDTO;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.NewsRepository;
import com.ais.saleportal.service.manager.NewsManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.Predicate;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class NewsManagementImpl implements NewsManagement {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final NewsRepository newsRepository;

    private final NewsMapper newsMapper;

    public static String errorNotFound = "News not found";

    @Transactional
    public Try<News> insertNews(NewsRequestDTO dto) {
      return Try.of(() -> {

          News news = newsMapper.toObject(dto);

          val now = Instant.now();
          news.setCreatedBy("");
          news.setCreatedDate(now);
          news.setLastModifiedBy("");
          news.setLastModifiedDate(now);

          news.setIsEnabled(false);

          return newsRepository.save(news);

      });
    }

    @Transactional
    public Try<News> updateNews(NewsRequestDTO dto) {
        return Try.of(() -> {

            News updatedNews = newsRepository.findById(dto.getId())
                    .map(o -> {
                        News news = newsMapper.toObject(dto);
                        news.setIsEnabled(o.getIsEnabled());
                        return news;
                    })
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));

            val now = Instant.now();
            updatedNews.setLastModifiedDate(now);
            return newsRepository.save(updatedNews);

        });
    }

    public Specification<News> getSpec(String type, Date fromDate, Date toDate) {
        return (root, query, builder) -> {
            final java.util.List<Predicate> predicates = new ArrayList<>();

            if (type != null) {
                predicates.add(builder.equal(root.get("type"), NewsType.valueOf(type)));
            }
            if (fromDate != null) {
                predicates.add(builder.greaterThanOrEqualTo(root.get("createdDate"), fromDate.toInstant()));
            }
            if (toDate != null) {
                predicates.add(builder.lessThanOrEqualTo(root.get("createdDate"), toDate.toInstant()));
            }

            if (predicates.isEmpty()) {
                throw new IllegalArgumentException("At least one filter (type, fromDate, toDate) must be provided.");
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }

    public List<News> listNews(String type, Date fromDate, Date toDate) {
        if (type == null && fromDate == null && toDate == null) {
            return List.ofAll(newsRepository.findAll());
        }

        return List.ofAll(newsRepository.findAll(getSpec(type, fromDate, toDate)));
    }

    public Option<News> detailNews(Long id) {
        return Option.ofOptional(newsRepository.findById(id));
    }

    @Transactional
    public Try<Boolean> setEnabledNews(Long id, Boolean isEnabled) {
        return Try.of(() -> {

            val updatedNews = newsRepository.findById(id)
                    .map(news -> {
                        news.setIsEnabled(isEnabled);
                        return news;
                    })
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));
            val now = Instant.now();
            updatedNews.setLastModifiedDate(now);
            newsRepository.save(updatedNews);

            return true;
        });
    }

    @Transactional
    public Try<Boolean> deleteNews(Long id) {
        return Try.of(() -> {
            val news = newsRepository.findById(id)
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));

            newsRepository.delete(news);

            return true;

        });
    }

    @Mapper(componentModel = "spring")
    public static abstract class NewsMapper {

        @Mapping(target = "objectType", expression = "java(toObjectType(dto.getObjectType()))")
        @Mapping(target = "type", expression = "java(toNewsType(dto.getType()))")
        public abstract News toObject(NewsRequestDTO dto);

        ObjectType toObjectType(String value) {
            return ObjectType.valueOf(value);
        }

        NewsType toNewsType(String value) {
            return NewsType.valueOf(value);
        }
    }

}