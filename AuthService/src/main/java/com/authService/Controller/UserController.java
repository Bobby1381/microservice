package com.authService.Controller;

import com.authService.Service.UserService;
import com.authService.dto.LoginRequest;
import com.authService.dto.UserRequest;
import com.authService.dto.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public ResponseEntity<UserRequest>register(@RequestBody UserRequest request){
        UserRequest userRequest=userService.register(request);
        return new ResponseEntity<>(userRequest, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse>login(@RequestBody LoginRequest request){
        UserResponse userResponse=userService.login(request);
        return new ResponseEntity<>(userResponse,HttpStatus.OK);
    }
}
