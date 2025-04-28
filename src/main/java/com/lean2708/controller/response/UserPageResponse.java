package com.lean2708.controller.response;

import lombok.*;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserPageResponse extends PageResponseAbstract implements Serializable {
    private List<UserResponse> users;
}
