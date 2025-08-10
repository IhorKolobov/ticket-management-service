package com.pleased.ticketing.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.JWEObject;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.DirectDecrypter;
import com.nimbusds.jose.crypto.DirectEncrypter;
import com.pleased.ticketing.config.JwtProperties;
import com.pleased.ticketing.model.JwePayload;
import com.pleased.ticketing.service.JweTokenService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.text.ParseException;
import java.util.Base64;
import java.util.List;

import static com.pleased.ticketing.common.ExceptionMessages.INVALID_JWE_PAYLOAD;
import static com.pleased.ticketing.common.JweConstants.JWT;
import static com.pleased.ticketing.common.JweConstants.ROLE;
import static com.pleased.ticketing.common.JweConstants.SECRET_KEY_ALGORITHM;

@Service
@RequiredArgsConstructor
public class JweTokenServiceImpl implements JweTokenService {

    private final ObjectMapper objectMapper;
    private final JwtProperties jwtProperties;

    private SecretKey secretKey;


    @PostConstruct
    public void init() {
        byte[] secretBytes = Base64.getDecoder().decode(jwtProperties.getSecret());
        this.secretKey = new SecretKeySpec(secretBytes, SECRET_KEY_ALGORITHM);
    }

    @Override
    public String generateToken(JwePayload payload) throws JOSEException, IOException {
        String json = objectMapper.writeValueAsString(payload);

        Payload jwePayload = new Payload(json);

        JWEHeader header = new JWEHeader.Builder(JWEAlgorithm.DIR, EncryptionMethod.A256GCM)
                .contentType(JWT)
                .build();

        JWEObject jweObject = new JWEObject(header, jwePayload);

        jweObject.encrypt(new DirectEncrypter(secretKey));

        return jweObject.serialize();
    }

    @Override
    public Authentication parseToken(String token) throws JOSEException, IOException, ParseException {
        JWEObject jweObject = JWEObject.parse(token);
        jweObject.decrypt(new DirectDecrypter(secretKey));

        String payload = jweObject.getPayload().toString();

        JwePayload jwePayload = objectMapper.readValue(payload, JwePayload.class);

        if (jwePayload.userId() == null || jwePayload.role() == null) {
            throw new JOSEException(INVALID_JWE_PAYLOAD);
        }

        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(ROLE + jwePayload.role());

        return new UsernamePasswordAuthenticationToken(
                jwePayload.userId(), null, List.of(authority)
        );
    }
}


