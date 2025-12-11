package com.ais.saleportal.web.rest.dto;

import com.ais.saleportal.web.rest.dto.BaseResponse.Ok;
import io.vavr.collection.List;
import io.vavr.control.Either;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.val;
import org.springframework.http.ResponseEntity;

public class ResponseEntityUtils {

   public static <T> ResponseEntity<BaseResponse<T>> processTry(Try<T> result) throws Throwable {
      val eit = result
         .<Either<Throwable, BaseResponse<T>>>fold(BaseResponse::errorEither, BaseResponse::dataEither);

      if (eit.isLeft()) {
         throw eit.getLeft();
      } else {
         return ResponseEntity.ok(eit.get());
      }
   }

   public static ResponseEntity<BaseResponse<Ok>> processTryBoolean(Try<Boolean> result) throws Throwable {
      val eit = result
         .<Either<Throwable, BaseResponse<Ok>>>fold(BaseResponse::errorEither, BaseResponse::okEither);

      if (eit.isLeft()) {
         throw eit.getLeft();
      } else {
         return ResponseEntity.ok(eit.get());
      }
   }

   public static <T> ResponseEntity<BaseResponse<List<T>>> processList(List<T> result) {
      return ResponseEntity.ok(BaseResponse.data(result));
   }

   public static <T> ResponseEntity<BaseResponse<Option<T>>> processOpt(Option<T> result) {
      return ResponseEntity.ok(BaseResponse.data(result));
   }
}
