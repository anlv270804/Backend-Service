package com.lean2708.controller;

import com.lean2708.controller.request.SignInRequest;
import com.lean2708.controller.response.TokenResponse;
import com.lean2708.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.AccessDeniedException;

@RestController
@Validated
@RequiredArgsConstructor
@Slf4j(topic = "AUTH-CONTROLLER")
@RequestMapping("/auth")
@Tag(name = "Auth Controller")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @Operation(summary = "access-token",
    description = "Get access token and refresh token by user name and password")
    @PostMapping("/access-token")
    public TokenResponse getAccessToken(@RequestBody SignInRequest request) throws AccessDeniedException {
        log.info("Access Token request");

        return authenticationService.getAccessToken(request);
    }

    @Operation(summary = "refresh-token",
            description = "Get new access token by refresh token")
    @PostMapping("/refresh-token")
    public TokenResponse getRefreshToken(@RequestBody String refreshToken){
        log.info("Refresh Token request");

        return TokenResponse.builder()
                .accessToken("DUMMY-NEW-ACCESS-TOKEN")
                .refreshToken("DUMMY-REFRESH-TOKEN")
                .build();

    }

}
