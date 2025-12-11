//package com.ais.saleportal.exception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.ResponseStatus;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.web.context.request.WebRequest;
//
//import java.util.Date;
//
///**
// * TokenControllerAdvice.
// *
// * @author duy123.
// * @version 1.0.
// * @since 12/09/2022 - 12:12 AM.
// * ^^ an effective coding day :))
// */
//@RestControllerAdvice
//public class TokenControllerAdvice {
//  @ExceptionHandler(value = TokenRefreshException.class)
//  @ResponseStatus(HttpStatus.FORBIDDEN)
//  public ErrorMessage handleTokenRefreshException(TokenRefreshException ex, WebRequest request) {
//    return new ErrorMessage(
//            HttpStatus.FORBIDDEN.value(),
//            new Date(),
//            ex.getMessage(),
//            request.getDescription(false));
//  }
//}
