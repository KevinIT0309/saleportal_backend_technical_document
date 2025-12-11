package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewsResponseDTO {
    private Long id;
    private String title;
    private String thumbnailName;
    private String thumbnailUrl;
    private Boolean isEnabled;
    private String objectType;
    private String type;
    private Long urlId;
    private String url;
    private String content;
    private String createdDate;
}
