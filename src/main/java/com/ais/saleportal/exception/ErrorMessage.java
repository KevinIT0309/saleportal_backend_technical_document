package com.ais.saleportal.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * ErrorMessage.
 *
 * @author duy123.
 * @version 1.0.
 * @since 12/09/2022 - 12:13 AM.
 * ^^ an effective coding day :))
 */
@Getter
@Setter
@AllArgsConstructor
public class ErrorMessage {
  private int value;
  private Date date;
  private String message;
  private String description;

}
