package com.pleased.ticketing.service;

import com.pleased.ticketing.model.User;

public interface UserService {

    User findUserByUsername(String username);
}
