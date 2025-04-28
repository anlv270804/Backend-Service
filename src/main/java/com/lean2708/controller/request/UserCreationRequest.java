package com.lean2708.controller.request;

import com.lean2708.common.Gender;
import com.lean2708.common.UserType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Setter
@Getter
public class UserCreationRequest implements Serializable {
    @NotBlank(message = "First Name không được để trống")
    private String firstName;
    @NotBlank(message = "Last Name không được để trống")
    private String lastName;
    private Gender gender;
    private Date birthday;
    private String username;

    @Email(message = "Email Invalid")
    private String email;
    private String phone;
    private UserType type;
    private List<AddressRequest> addresses;
}
