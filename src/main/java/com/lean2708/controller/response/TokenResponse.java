package com.lean2708.controller.response;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@Builder
public class TokenResponse implements Serializable {
    private String accessToken;
    private String refreshToken;
}
