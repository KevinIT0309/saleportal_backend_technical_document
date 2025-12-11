package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * MaterialRelatedResponseDTO.
 *
 * @author duy123.
 * @version 1.0.
 * @since 03/03/2022 - 7:36 PM.
 * ^^ an effective coding day :))
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
public class MaterialRelatedResponseDTO extends MaterialDetailResponseDTO {
  private String baseUnit;
  private String salesDoctype;
  private String division;
  private String distributionChannel;
  private String salesOrganization;
  private String plant;
  private String relationType;
}
