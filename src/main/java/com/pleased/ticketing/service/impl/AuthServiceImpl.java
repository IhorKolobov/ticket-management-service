package com.pleased.ticketing.service.impl;

import com.nimbusds.jose.JOSEException;
import com.pleased.ticketing.dto.LoginRequestDTO;
import com.pleased.ticketing.exception.AuthenticationException;
import com.pleased.ticketing.model.JwePayload;
import com.pleased.ticketing.model.User;
import com.pleased.ticketing.service.AuthService;
import com.pleased.ticketing.service.JweTokenService;
import com.pleased.ticketing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;

import static com.pleased.ticketing.common.ExceptionMessages.INVALID_CREDENTIALS;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final JweTokenService jweTokenService;

    @Override
    public String loginAndGenerateToken(LoginRequestDTO loginRequest) throws JOSEException, IOException, AuthenticationException {
        User user = userService.findUserByUsername(loginRequest.username());

        if (user == null || !user.getPassword().equals(loginRequest.password())) {
            throw new AuthenticationException(INVALID_CREDENTIALS) {};
        }

        JwePayload payload = new JwePayload(user.getUserId().toString(), user.getRole().name());

        return jweTokenService.generateToken(payload);
    }
}

