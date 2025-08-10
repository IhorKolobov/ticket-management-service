package com.pleased.ticketing.controller;

import com.nimbusds.jose.JOSEException;
import com.pleased.ticketing.dto.LoginRequestDTO;
import com.pleased.ticketing.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;

import static com.pleased.ticketing.common.JweConstants.TOKEN;
import static com.pleased.ticketing.common.LogMessages.LOGIN_REQUEST_RECEIVED_FOR_USERNAME;
import static com.pleased.ticketing.common.LogMessages.LOGIN_SUCCESSFUL_FOR_USERNAME;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody @Valid LoginRequestDTO loginRequest)
            throws JOSEException, IOException {
        log.info(LOGIN_REQUEST_RECEIVED_FOR_USERNAME, loginRequest.username());
        String token = authService.loginAndGenerateToken(loginRequest);
        log.info(LOGIN_SUCCESSFUL_FOR_USERNAME, loginRequest.username());
        return ResponseEntity.ok(Map.of(TOKEN, token));
    }
}


