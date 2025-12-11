package com.ais.saleportal.web.rest.v1;


import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.LoginRequestDTO;
import com.ais.saleportal.dto.request.RegisterForSapUserRequestDTO;
import com.ais.saleportal.dto.request.RegisterRequestDTO;
import com.ais.saleportal.dto.request.ResetPasswordRequestDTO;
import com.ais.saleportal.service.endservice.UserService;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthResourcesAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private UserService userService;

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequestDTO dto){
        logger.info(">>>>> Rest request to login >>>>> : {}", dto);
        val result = userService.login(dto);
        return new ResponseEntity<>(
                    RestResponseUtils.create(result,"Login Success", 200,
            "Login Failure", HttpStatus.UNAUTHORIZED.value()),
            HttpStatus.OK
        );

    }

    @GetMapping("/auth/profile")
    public ResponseEntity<?> profile(){
        logger.info(">>>>> Rest request to get user profile >>>>>");
        val result = userService.profile();
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Retrieve profile of user success", 200,
            "Retrieve profile of user failure", HttpStatus.UNAUTHORIZED.value()),
            HttpStatus.OK
        );
    }

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequestDTO dto){
        logger.info(">>>>> register >>>>> : {}", dto);
        val result = userService.register(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Register Success", 200,
            "Register failure", HttpStatus.BAD_REQUEST.value()),
            HttpStatus.OK

        );
    }

    @PostMapping("/auth/register_for_sap_user")
    public ResponseEntity<?> register_for_sap_user(@RequestBody @Valid RegisterForSapUserRequestDTO dto){
        logger.info(">>>>> register_for_sap_user >>>>> : {}", dto);
        val result = userService.register(dto);
        return new ResponseEntity<>(
                RestResponseUtils.create(result,"Register Success", 200,
                        "Register failure", HttpStatus.BAD_REQUEST.value()),
                HttpStatus.OK

        );
    }

    @PostMapping("/auth/resetPassword")
    public ResponseEntity<?> resetPassword(@RequestBody @Valid ResetPasswordRequestDTO dto){
        logger.info(">>>>> Rest request to register >>>>> : {}", dto);
        val result = userService.resetPassword(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Reset password Success", 200,
            "Reset password failure", 400),
            HttpStatus.OK
        );
    }


}


/* backup space */
//    @PostMapping("/auth/refreshtoken")
//    public ResponseEntity<?> refreshtoken(@Valid @RequestBody TokenRefreshRequest request) {
//        String requestRefreshToken = request.getRefreshToken();
//        return refreshTokenService.findByToken(requestRefreshToken)
//                .map(refreshTokenService::verifyExpiration)
//                .map(RefreshToken::getUser)
//                .map(user -> {
//                    String token = jwtProvider.generateTokenFromUsername(user.getUsername());
//                    return ResponseEntity.ok(new TokenRefreshResponse(token, requestRefreshToken));
//                })
//                .orElseThrow(() -> new TokenRefreshException(requestRefreshToken,
//                        "Refresh token is not in database!"));
//    }
