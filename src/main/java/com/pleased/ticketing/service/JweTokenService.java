package com.pleased.ticketing.service;

import com.nimbusds.jose.JOSEException;
import com.pleased.ticketing.model.JwePayload;
import org.springframework.security.core.Authentication;

import java.io.IOException;
import java.text.ParseException;

public interface JweTokenService {

    String generateToken(JwePayload payload) throws JOSEException, IOException;

    Authentication parseToken(String token) throws JOSEException, IOException, ParseException;
}
