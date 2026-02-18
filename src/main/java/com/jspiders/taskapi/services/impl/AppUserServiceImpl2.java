package com.jspiders.taskapi.services.impl;

import com.jspiders.taskapi.data.tasks.Task;
import com.jspiders.taskapi.data.tasks.TaskDTO;
import com.jspiders.taskapi.data.tasks.TaskRepository;
import com.jspiders.taskapi.data.users.*;
import com.jspiders.taskapi.errors.DuplicateUserException;
import com.jspiders.taskapi.services.AppUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppUserServiceImpl2 implements AppUserService {
    private final AppUserRepository appUserRepository;
    private final ObjectMapper mapper;
    private final TaskRepository taskRepository;


    @Override
    public ResponseEntity<CreateUserResponse> createUser(CreateUserRequest createUserRequest) {
        //Data verification
        boolean exists=appUserRepository.existsByEmailOrMobile(createUserRequest.getEmail(),
                createUserRequest.getMobile());
        if(exists==true){
            throw  new DuplicateUserException("user with given email and mobile already exists");
        }


        AppUser appUser=mapper.convertValue(createUserRequest, AppUser.class);
        appUser.setActive(true);

        AppUser appUser1=appUserRepository.save(appUser);
        Long userId=appUser1.getUserId();
        CreateUserResponse response=new CreateUserResponse();
        response.setUserId(userId);
        response.setMessage("user created");




        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<String> updateUser() {

            return null;
    }

    @Override
    public ResponseEntity<String> deleteUser(String email, String mobile, String password) {
        return null;
    }

    @Override
    public ResponseEntity<List<AppuserDto>> getAllUsers(Long userId) {
        boolean isPresent = appUserRepository.existsById(userId);
        if(isPresent==false)
        {
            log.info("AppUserServiceImpl --> createUser()");
            //
            throw new IllegalArgumentException("Security ERROR : USERID is not VALID");
        }

        log.info("AppUserServiceImpl --> createUser()");
        //logics

        List<AppUser> appUserList=appUserRepository.findAll();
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
        log.info("getuserById()");
        //perform db operations(GET USER FROM DB)
        //AppUser appUser=userDb.get(userid)

        Optional<AppUser> optional = appUserRepository.findById(userId);
        AppUser appUser = optional.get();
        AppuserDto appuserDto=mapper.convertValue(appUser,AppuserDto.class);


        List<Task> taskList = taskRepository.findAll();
        List<TaskDTO> taskDtoList = new ArrayList<>();

        for (Task task:taskList) {
            TaskDTO taskDTO =  mapper.convertValue(task,TaskDTO.class);
            taskDtoList.add(taskDTO);
        }

        appuserDto.setTaskList(taskDtoList);

        //return response object
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(appuserDto);



    }

    @Override
    public ResponseEntity<AppuserDto> getUserByEmail(String email) {

           Optional<AppUser> optional = appUserRepository.findByEmail(email);
            AppUser appUser = optional.get();
            AppuserDto appUserDTO = mapper.convertValue(appUser,AppuserDto.class);
            log.info("appUserDTO {}",appUserDTO);
            return ResponseEntity.ok().body(appUserDTO);




    }

    @Override
    public ResponseEntity<LoginResponse> login(LoginRequest loginRequest) {
        String userId;
        LoginResponse loginResponse1;
        log.info("inside login()");
        boolean isPresent=appUserRepository.existsByEmailAndPassword(loginRequest.getEmail(),
                loginRequest.getPassword());
        if(isPresent==true){
            Optional<AppUser> userOptional=appUserRepository.findByEmail(loginRequest.getEmail());
            AppUser appUser=userOptional.get();
             loginResponse1=mapper.convertValue(appUser,LoginResponse.class);
             loginResponse1.setMessage("login successful");
            //userId=String.valueOf(appUser.getUserId());
        }
        else{
            throw new IllegalArgumentException("invalid username and password");
        }
        return ResponseEntity.ok(loginResponse1);
    }

    @Override
    public ResponseEntity<String> updateUserEmail(Long userId, UpdateUserEmailRequest updateUserEmailRequest) {
        log.info("updateUserEmail()");
        boolean isPresent = appUserRepository.existsById(userId);
        if(isPresent==false)
        {
            log.info("AppUserServiceImpl --> createUser()");
            //
            throw new IllegalArgumentException("Security ERROR : USERID is not VALID");
        }
        log.info("no exception occured");
        Optional<AppUser> optionalEmailAndUserId = appUserRepository.findByEmailAndUserId(updateUserEmailRequest.getUserId(),updateUserEmailRequest.getOldEmail());
        if(optionalEmailAndUserId.isEmpty()){
            throw new IllegalArgumentException("user with this email and userid not exist");
        }
        else{
            AppUser appUser=optionalEmailAndUserId.get();
            appUser.setEmail(updateUserEmailRequest.getNewEmail());
            appUserRepository.save(appUser);

        }

        return ResponseEntity.ok("user updated");
    }
}
