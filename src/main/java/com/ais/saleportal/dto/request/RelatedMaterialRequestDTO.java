package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * RelatedMaterialRequestDTO.
 *
 * @author duy123.
 * @version 1.0.
 * @since 03/03/2022 - 8:14 PM.
 * ^^ an effective coding day :))
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class RelatedMaterialRequestDTO extends MaterialDetailRequestDTO implements Serializable {
  @Serial
  private static final long serialVersionUID = 1052353281986326163L;
}
