package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.domain.Material;
import com.ais.saleportal.dto.data.RestResponseUtils;
import com.google.zxing.WriterException;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.io.IOException;

@RestController
@RequestMapping("/")
public class InitResourcesAPI {

    @GetMapping("/")
    public ResponseEntity<?> initPage() throws WriterException, IOException {
        return new ResponseEntity<>(
            "This is the Java backend by AIS team", HttpStatus.OK
        );
    }
}
