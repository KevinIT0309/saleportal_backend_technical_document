package com.ais.saleportal.web.rest.dto;

import com.ais.saleportal.errors.BaseError;
import com.ais.saleportal.errors.ErrorMany;
import io.vavr.collection.List;
import io.vavr.control.Either;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseResponse<T> {

    private T data;
    private List<String> errors;


    public static <T> BaseResponse<T> data(T data) {
        return new BaseResponse<>(data, List.empty());
    }


    public static BaseResponse<Ok> ok(boolean ok) {
        return data(new Ok(ok));
    }

    public static BaseResponse<Ok> ok() {
        return data(new Ok(true));
    }


    public static <T> Either<Throwable, BaseResponse<T>> dataEither(T data) {
        return Either.right(new BaseResponse<>(data, List.empty()));
    }

    public static Either<Throwable, BaseResponse<Ok>> okEither(boolean ok) {
        return dataEither(new Ok(ok));
    }

    public static Either<Throwable, BaseResponse<Ok>> okEither() {
        return dataEither(new Ok(true));
    }

    private static boolean isUserError(Throwable error) {
        return (error instanceof BaseError bError && !bError.isSystemError());
    }

    public static <T> Either<Throwable, BaseResponse<T>> errorEither(Throwable error) {
        if (isUserError(error)) {
            error.printStackTrace();
            return Either.right(new BaseResponse<>(null, List.of(error.getMessage())));
        } else {
            return Either.left(error);
        }
    }


    public static <T> Either<Throwable, BaseResponse<T>> errorEithers(List<Throwable> errors) {
        if (errors.forAll(BaseResponse::isUserError)) {
            errors.getOrElse(() -> new Throwable("Empty error list"))
               .printStackTrace();
            return Either.right(new BaseResponse<>(null, errors.map(Throwable::getMessage)));
        } else {
            return Either.left(new ErrorMany(errors));
        }
    }

    @lombok.Data
    @AllArgsConstructor
    public static class Ok {

        Boolean ok;

    }
}
