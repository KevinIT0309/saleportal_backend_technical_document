package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * ObjectCodeMaterialResponseDTO.
 *
 * @author duy123.
 * @version 1.0.
 * @since 03/03/2022 - 11:30 PM.
 * ^^ an effective coding day :))
 */

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ObjectCodeMaterialRequestDTO extends MaterialDetailRequestDTO implements Serializable {
  @Serial
  private static final long serialVersionUID = 1052353281986326163L;
  private String objectCode;
}
