package com.pleased.ticketing.service;

import com.nimbusds.jose.JOSEException;
import com.pleased.ticketing.dto.LoginRequestDTO;

import java.io.IOException;

public interface AuthService {

    String loginAndGenerateToken(LoginRequestDTO loginRequest) throws JOSEException, IOException;
}
