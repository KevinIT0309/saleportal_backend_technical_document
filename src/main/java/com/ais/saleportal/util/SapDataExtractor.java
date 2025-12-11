package com.ais.saleportal.util;

import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SapDataExtractor {


    public static Optional<Object> extractSapResponse(ResponseEntity<Map> response) {
        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            Object dObject = response.getBody().get("d");

            if (dObject instanceof Map dMap) {
                if (dMap.containsKey("results")) {
                    Object resultsObj = dMap.get("results");
                    if (resultsObj instanceof List resultsList && !resultsList.isEmpty()) {
                        return Optional.of(resultsList); // Return entire list
                    }
                } else {
                    return Optional.of(dMap); // Return single object
                }
            }
        }
        return Optional.empty();
    }

//    public static Optional<Map<String, Object>> extractSapEntry(ResponseEntity<Map> response) {
//        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
//            Object dObject = response.getBody().get("d");
//
//            if (dObject instanceof Map dMap) {
//                if (dMap.containsKey("results")) {
//                    List<Map<String, Object>> results = (List<Map<String, Object>>) dMap.get("results");
//                    if (results.size() == 1) return Optional.of(results.get(0));
//                } else {
//                    return Optional.of(dMap); // single object
//                }
//            }
//        }
//        return Optional.empty();
//    }



}
