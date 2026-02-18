package com.jspiders.taskapi.controllers;

import com.jspiders.taskapi.data.users.*;
import com.jspiders.taskapi.services.AppUserService;
import com.jspiders.taskapi.services.impl.AppUserServiceImpl2;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@Slf4j
public class UserController {
    private final Logger logger= LoggerFactory.getLogger(UserController.class);
    private final AppUserServiceImpl2 appUserService;
    @Autowired
    public UserController(AppUserServiceImpl2 appUserService){

        this.appUserService=appUserService;

    }
    @PostMapping
    public ResponseEntity<CreateUserResponse> addUser(@RequestBody @Valid CreateUserRequest createUserRequest){
        log.info("adduser()");
        System.out.println("UserController --> addUser()");
        ResponseEntity<CreateUserResponse> response = appUserService.createUser(createUserRequest);
        return response;
    }
    @PatchMapping
    public ResponseEntity<String> updateUser(@RequestHeader Long userId,@RequestBody @Valid UpdateUserEmailRequest updateUserEmailRequest){
        log.info("UserController --> updateUser()");
        ResponseEntity<String> response = appUserService.updateUserEmail(userId,updateUserEmailRequest);
        return response;
    }
    @DeleteMapping
    public ResponseEntity<String> deleteUser(String email,String mobile,String password){
        System.out.println("UserController --> deleteUser()");
        ResponseEntity<String> response = appUserService.deleteUser(email,mobile,password);
        return response;
    }
    @GetMapping
    public ResponseEntity<List<AppuserDto>> getAllUsers(@RequestHeader Long userId){
        System.out.println("UserController --> getAllUsers()");
        ResponseEntity<List<AppuserDto>> response = appUserService.getAllUsers(userId);
        return response;
    }
    @GetMapping("/{userId}")
    ResponseEntity<AppuserDto> getUserById(@PathVariable Long userId){
        System.out.println("UserController --> getUserById()");
         return appUserService.getUserById(userId);

    }
    @PostMapping("/login")
    ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        log.info("login()");
        ResponseEntity<LoginResponse> response=appUserService.login(loginRequest);
        return response;

    }





}
