package com.lean2708.controller.request;

import com.lean2708.common.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Getter
@ToString
public class UserUpdateRequest implements Serializable {
    @NotNull(message = "ID không được để trống")
    @Min(value = 1, message = "id max be equals or greater than 1")
    private Long id;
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
    private List<AddressRequest> addresses;
}
