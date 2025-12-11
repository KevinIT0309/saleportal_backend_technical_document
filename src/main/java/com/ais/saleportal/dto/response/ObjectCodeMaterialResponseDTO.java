package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ObjectCodeMaterialResponseDTO.
 *
 * @author duy123.
 * @version 1.0.
 * @since 03/03/2022 - 11:30 PM.
 * ^^ an effective coding day :))
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ObjectCodeMaterialResponseDTO {
  private String objectCode;
  private String id;
  private String language;
  private String description;
}
