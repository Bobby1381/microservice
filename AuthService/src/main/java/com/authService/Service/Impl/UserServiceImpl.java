package com.authService.Service.Impl;

import com.authService.Config.JwtFilter;
import com.authService.Config.JwtUtils;
import com.authService.Repository.UserRepository;
import com.authService.Service.UserService;
import com.authService.dto.LoginRequest;
import com.authService.dto.UserRequest;
import com.authService.dto.UserResponse;
import com.authService.exception.BadRequestException;
import com.authService.exception.ResourceNotFound;
import com.authService.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtils utils;
    @Override
    public UserRequest register(UserRequest request) {
        if(userRepository.existsByUsername(request.getUsername())){
            throw new BadRequestException("User aleready Exist");
        }
        User user=new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        User save = userRepository.save(user);
        UserRequest userRequest=new UserRequest();
        userRequest.setFirstName(save.getFirstName());
        userRequest.setLastName(save.getLastName());
        userRequest.setUsername(save.getUsername());
        userRequest.setPassword(save.getPassword());
        userRequest.setRole(save.getRole());



        return userRequest;
    }

    @Override
    public UserResponse login(LoginRequest request) {

        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        UserDetails userDetails = (UserDetails) authenticate.getPrincipal();
        String token = utils.generateToken(userDetails);
        String role=userDetails.getAuthorities().iterator().next().getAuthority();
        UserResponse userResponse=new UserResponse();
        userResponse.setToken(token);
        userResponse.setRole(role);

        return userResponse;
    }
}
