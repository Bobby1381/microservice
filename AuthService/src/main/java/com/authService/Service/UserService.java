package com.authService.Service;

import com.authService.dto.LoginRequest;
import com.authService.dto.UserRequest;
import com.authService.dto.UserResponse;

public interface UserService {
    UserRequest register(UserRequest request) ;

    UserResponse login(LoginRequest request);
}
