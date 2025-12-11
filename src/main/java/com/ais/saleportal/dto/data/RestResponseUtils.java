package com.ais.saleportal.dto.data;

import io.vavr.control.Try;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;

public class RestResponseUtils {

    public static <T> GenericBaseResponse<?> create(Try<T> result,
                                                    String successStatus, Integer successCode,
                                                    String failureStatus, Integer failureCode){
        if (result instanceof Try.Success){ // Success
            GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder()
                    .status(successStatus).code(successCode).message("Success")
                    .build();
            return new GenericBaseResponse<>(result.get(),meta);
        }
        else { // Failure
            GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder()
                    .status(failureStatus).code(failureCode).message(result.getCause().getMessage())
                    .build();
            return new GenericBaseResponse<>(new EmptyDataObject(), meta);
        }
    }

    public static <T> GenericBaseResponse<?> create(Page<T> result, String successStatus, Integer successCode){
        GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder()
                .status(successStatus).code(successCode).message("success").build();
        return new GenericBaseResponse<>(result.get(),meta);
    }

    public static <T> GenericBaseResponse<?> create(List<T> result, String successStatus, Integer successCode){
        GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder()
                .status(successStatus).code(successCode).message("success").build();
        return new GenericBaseResponse<>(result,meta);
    }


    public static <T> GenericBaseResponse<?> create(T result,
                                                    String successStatus, Integer successCode,
                                                    String failureStatus, Integer failureCode){
        if (result instanceof Try.Success){ // Success
            GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder()
                    .status(successStatus).code(successCode).message("Success")
                    .build();
            return new GenericBaseResponse<>(result,meta);
        }
        else { // Failure
            GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder()
                    .status(failureStatus).code(failureCode).message("Failure")
                    .build();
            return new GenericBaseResponse<>(new EmptyDataObject(), meta);
        }
    }

    public static <T> GenericBaseResponse<?> create(Map<String, List<T>> result,
                                                    String successStatus, Integer successCode,
                                                    String failureStatus, Integer failureCode){
        GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder()
                .status(successStatus).code(successCode).message("success").build();
        return new GenericBaseResponse<>(result,meta);
    }

//    public static <T> GenericBaseResponse<?> create(Try<Map<String, Object>> result){
//        GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder().build();
//        return new GenericBaseResponse<>(result.get(),meta);
//    }

    public static <T> GenericBaseResponse<?> create(Try<List<Map<String, Object>>> result){
        GenericBaseResponse.Meta meta = GenericBaseResponse.Meta.builder().build();
        return new GenericBaseResponse<>(result.get(),meta);
    }



}
