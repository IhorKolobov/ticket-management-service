package com.pleased.ticketing.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class User {
    private UUID userId;
    private String username;
    private String password;
    private Role role;
}
