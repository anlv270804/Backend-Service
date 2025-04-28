package com.lean2708.controller.response;

import com.lean2708.common.Gender;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.util.Date;

@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class UserResponse implements Serializable {

     Long id;
     String firstName;
     String lastName;
     Gender gender;
     Date birthday;
     String username;
     String email;
     String phone;

}
