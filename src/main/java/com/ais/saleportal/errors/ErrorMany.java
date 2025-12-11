package com.ais.saleportal.errors;

import io.vavr.collection.List;

public class ErrorMany extends BaseError {

   private final List<Throwable> errors;

   public ErrorMany(List<Throwable> errors) {
      super(
         errors.exists(e -> e instanceof BaseError baseError && baseError.isSystemError()),
         errors.getOrElse(new Throwable("Empty error list")));
      this.errors = errors;
   }

   public List<Throwable> getErrors() {
      return errors;
   }
}