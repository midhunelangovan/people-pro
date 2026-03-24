package com.peoplepro.authservice.Controller;

import com.peoplepro.authservice.Util.UserResponse;
import com.peoplepro.authservice.Util.UserRequest;
import com.peoplepro.authservice.service.AuthorizationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthorizationService authorizationService;

    public AuthenticationController(AuthorizationService authorizationService) {
        this.authorizationService = authorizationService;
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> userLoginValidation(
            @RequestBody UserRequest userRequest
    ) {
        UserResponse response =  authorizationService.validateUserLogin(userRequest);
        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }

}
