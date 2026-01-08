package com.example.userservice.controllers;

import com.example.userservice.dtos.LoginRequestDto;
import com.example.userservice.dtos.SignupRequestDto;
import com.example.userservice.dtos.UserDto;
import com.example.userservice.dtos.ValidateRequestDto;
import com.example.userservice.models.Token;
import com.example.userservice.models.User;
import com.example.userservice.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public UserDto signup(@RequestBody SignupRequestDto requestDto) {
        User user = userService.signup(requestDto.getEmail(), requestDto.getName(), requestDto.getPassword());
        return UserDto.from(user);
    }

    @PostMapping("/login")
    public Token login(@RequestBody LoginRequestDto requestDto) {
        return userService.login(requestDto.getEmail(), requestDto.getPassword());
    }

    @PostMapping("/validate/{token}")
    public UserDto validate(@PathVariable String token) {
        try {
            return UserDto.from(userService.validateToken(token));
        } catch (Exception e) {
            return  null;
        }
    }

    @GetMapping("/test")
    public String test() {
        return "Success";
    }
}
