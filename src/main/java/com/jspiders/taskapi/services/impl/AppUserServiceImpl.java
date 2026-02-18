package com.jspiders.taskapi.services.impl;

import com.jspiders.taskapi.data.users.*;
import com.jspiders.taskapi.errors.InvalidNameException;
import com.jspiders.taskapi.services.AppUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService {
    private static Map<Long,AppUser> userDb=new HashMap<>();
    private  final ObjectMapper mapper;
    private final AppUserRepository appUserRepository;
    @Override
    public ResponseEntity<CreateUserResponse> createUser(CreateUserRequest createUserRequest) {
        System.out.println("AppUserServiceImpl --> createUser()");

//        if(createUserRequest.getName()!=null && createUserRequest.getName().length()<1){
//            InvalidNameException ex=new InvalidNameException("invalid name/name cannot be blank");
//            throw ex;
//        }
//        Long userId=saveUser(createUserRequest);
        AppUser appUser=mapper.convertValue(createUserRequest,AppUser.class);
        appUser.setActive(true);

        AppUser appUser1=appUserRepository.save(appUser);
        Long userId=appUser1.getUserId();



        CreateUserResponse createUserResponse=new CreateUserResponse();
        createUserResponse.setUserId(userId);
        createUserResponse.setMessage("User created");



        //logics
        return  ResponseEntity.status(HttpStatus.OK).body(createUserResponse);
    }

    @Override
    public ResponseEntity<String> updateUser() {
        System.out.println("AppUserServiceImpl --> updateUser()");
        //logics
        return  ResponseEntity.status(HttpStatus.OK).body("user updated");
    }

    @Override
    public ResponseEntity<String> deleteUser(String email, String mobile, String password) {
        System.out.println("AppUserServiceImpl --> createUser()");
        //logics
        return  ResponseEntity.status(HttpStatus.OK).body("User deleted successfull");
    }

    @Override
    public ResponseEntity<List<AppuserDto>> getAllUsers(Long userId) {
        System.out.println("AppUserServiceImpl --> createUser()");
        //logics
        Collection<AppUser> values=userDb.values();
        List<AppUser> appUserList=new ArrayList<>(values);
        List<AppuserDto> appuserDtoList=new ArrayList<>();


        for(AppUser appUser:appUserList){
            AppuserDto appuserDto=mapper.convertValue(appUser,AppuserDto.class);
//            appuserDto.setUserId(appUser.getUserId());
//            appuserDto.setActive(appUser.isActive());
//            appuserDto.setName(appUser.getName());
//            appuserDto.setMobile(appUser.getMobile());
//            appuserDto.setEmail(appUser.getEmail());
            appuserDtoList.add(appuserDto);
        }






        return  ResponseEntity.status(HttpStatus.OK).body(appuserDtoList);

    }

    @Override
    public ResponseEntity<AppuserDto> getUserById(Long userId) {
        System.out.println("AppUserServiceImpl --> createUser()");
        //logics
        AppUser appUser=userDb.get(userId);
        AppuserDto appuserDto=new AppuserDto();
//        appuserDto.setName(appUser.getName());
//        appuserDto.setEmail(appUser.getEmail());
//        appuserDto.setMobile(appUser.getMobile());
//        appuserDto.setActive(appUser.isActive());
//        appuserDto.setUserId(appUser.getUserId());


        mapper.convertValue(appUser,AppuserDto.class);

        return  ResponseEntity.status(HttpStatus.OK).body(appuserDto);
    }

    @Override
    public ResponseEntity<AppuserDto> getUserByEmail(String email) {
        return null;
    }

    @Override
    public ResponseEntity<LoginResponse> login(LoginRequest loginRequest) {
        return null;
    }

    @Override
    public ResponseEntity<String> updateUserEmail(Long userId, UpdateUserEmailRequest updateUserEmailRequest) {
        return null;
    }

    private Long saveUser(CreateUserRequest createUserRequest){
        AppUser appUser=new AppUser();
        appUser.setName(createUserRequest.getName());
        appUser.setEmail(createUserRequest.getEmail());
        appUser.setMobile(createUserRequest.getMobile());
        appUser.setPassword(createUserRequest.getPassword());
        Random random=new Random();
        Long userId=random.nextLong();
        appUser.setUserId(userId);
        appUser.setActive(true);
        userDb.put(userId,appUser);
        return userId;
    }
}
