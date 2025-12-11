package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttachmentRequestDTO {
    private Long id;
    private Long objectId;
    private String nameFile;
    private String resourceType;
    private String url;
}
