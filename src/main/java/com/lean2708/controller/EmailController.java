package com.lean2708.controller;

import com.lean2708.service.EmailService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@Validated
@RequiredArgsConstructor
@Slf4j(topic = "EMAIL-CONTROLLER")
@Tag(name = "Email Controller")
public class EmailController {

    private final EmailService emailService;

    @GetMapping("/send-email")
    public void send(@RequestParam String to,@RequestParam String subject, @RequestParam String content){
        log.info("Send Email to: {}", to);
        emailService.send(to, subject, content);
        log.info("Email Sent");
    }

    @GetMapping("/verify-email")
    public void emailVerification(@RequestParam String to,@RequestParam String name) throws IOException {
        log.info("Verifycation Email to: {}", to);
        emailService.emailVerification(to, name);
        log.info("Email Sent");

    }
}
