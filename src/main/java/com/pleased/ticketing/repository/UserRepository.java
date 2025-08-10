package com.pleased.ticketing.repository;

import com.pleased.ticketing.model.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findByUsername(String username);
}
