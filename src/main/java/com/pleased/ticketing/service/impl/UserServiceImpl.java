package com.pleased.ticketing.service.impl;

import com.pleased.ticketing.model.User;
import com.pleased.ticketing.repository.UserRepository;
import com.pleased.ticketing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}

