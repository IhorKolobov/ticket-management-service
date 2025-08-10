package com.pleased.ticketing.repository.impl;

import com.pleased.ticketing.model.Role;
import com.pleased.ticketing.model.User;
import com.pleased.ticketing.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private static final Map<String, User> USERS = Map.of(
            "john", new User(UUID.fromString("11111111-1111-1111-1111-111111111111"), "john", "pass123", Role.USER),
            "agent1", new User(UUID.fromString("22222222-2222-2222-2222-222222222222"), "agent1", "agentpass", Role.AGENT)
    );

    @Override
    public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(USERS.get(username));
    }
}

