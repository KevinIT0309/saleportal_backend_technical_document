package com.ais.saleportal.errors;

public class BaseError extends Throwable {

   private final Boolean isSystemError;

   public BaseError(Boolean isSystemError, String message) {
      super(message);
      this.isSystemError = isSystemError;
   }

   public BaseError(Boolean isSystemError, Throwable cause) {
      super(cause);
      this.isSystemError = isSystemError;
   }

   public Boolean isSystemError() {
      return isSystemError;
   }
}
