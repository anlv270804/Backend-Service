package com.lean2708.service;

import com.lean2708.controller.request.SignInRequest;
import com.lean2708.controller.response.TokenResponse;

import java.nio.file.AccessDeniedException;

public interface AuthenticationService {

    TokenResponse getAccessToken(SignInRequest request) throws AccessDeniedException;

    TokenResponse getRefreshToken(String request);
}
