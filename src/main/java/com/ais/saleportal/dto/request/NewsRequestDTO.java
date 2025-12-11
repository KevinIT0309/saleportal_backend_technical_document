package com.ais.saleportal.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewsRequestDTO {
    private Long id;
    private String title;
    private String objectType;
    private String type;
    private String content;
    private Long urlId;
    private String url;
}
