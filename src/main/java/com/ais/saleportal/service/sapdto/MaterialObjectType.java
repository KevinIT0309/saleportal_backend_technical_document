package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * MaterialObjectType.
 *
 * @author duy123.
 * @version 1.0.
 * @since 03/03/2022 - 11:39 PM.
 * ^^ an effective coding day :))
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaterialObjectType {

  @JsonProperty("d")
  private DataObjectType data;

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  public static class DataObjectType {
    @JsonProperty("results")
    private List<EntryObjectType> results = new ArrayList<>();
  }

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  public static class EntryObjectType {
    @JsonProperty("__metadata")
    private MetaData __metadata;
    @JsonProperty("ObjectCode")
    private String objectCode;

    @JsonProperty("Id")
    private String id;

    @JsonProperty("Language")
    private String language;

    @JsonProperty("Description")
    private String description;



  }
}
