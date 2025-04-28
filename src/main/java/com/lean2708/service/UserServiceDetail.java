package com.lean2708.service;

import com.lean2708.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j(topic = "USER-SERVICE-DETAIL")
@Service
public class UserServiceDetail {

    private final UserRepository userRepository;

    public UserDetailsService userDetailsService(){
        return userRepository::findByUsername;
    }
}
