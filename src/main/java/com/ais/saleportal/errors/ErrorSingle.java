package com.ais.saleportal.errors;

public class ErrorSingle extends BaseError {

   public ErrorSingle(Boolean isSystemError, String message) {
      super(isSystemError, message);
   }

   public ErrorSingle(Boolean isSystemError, Throwable cause) {
      super(isSystemError, cause);
   }
}
