package com.pleased.ticketing.util;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import static com.pleased.ticketing.common.ExceptionMessages.NO_ROLE_ASSIGNED;
import static org.springframework.security.core.context.SecurityContextHolder.getContext;

@Component
public class SecurityUtils {

    public String getUserId() {
        Authentication auth;
        auth = getContext().getAuthentication();
        return (String) auth.getPrincipal();
    }

    public String getUserRole() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getAuthorities().stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElseThrow(() -> new AccessDeniedException(NO_ROLE_ASSIGNED));
    }
}
