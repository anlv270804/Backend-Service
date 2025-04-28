package com.lean2708.service;

import com.lean2708.controller.request.UserCreationRequest;
import com.lean2708.controller.request.UserPasswordRequest;
import com.lean2708.controller.request.UserUpdateRequest;
import com.lean2708.controller.response.UserPageResponse;
import com.lean2708.controller.response.UserResponse;

import java.util.List;

public interface UserService {

    UserPageResponse findAll(String keyword, String sort, int page, int pageSize);

    UserResponse findById(Long id);

    UserResponse findByUsername(String username);

    UserResponse findByEmail(String email);

    Long save(UserCreationRequest request);

    void update(UserUpdateRequest request);

    void changePassword(UserPasswordRequest request);

    void delete(Long id);
}
