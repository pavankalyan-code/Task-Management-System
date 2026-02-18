package com.jspiders.taskapi.data.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class CreateUserRequest {
    @Length(min = 3,max = 45,message = "name should min = 3 and max =45 char only")
    @NotBlank(message = "Name cannot be empty")
    private String name;

    @Email(message = "Invalid Email id format")
    @NotBlank(message = "email cannot be empty")
    private  String email;

    @Length(min = 10,max = 10,message = "Mobile no should be 10 digits only")
    @NotBlank(message = "mobile cannot be empty")
    private String mobile;

    @Length(min = 3,max = 15,message = "password should min = 3 and max =15 char only")
    @NotBlank(message = "password cannot be empty")
    private String password;


}
