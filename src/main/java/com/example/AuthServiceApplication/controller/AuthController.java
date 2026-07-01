package com.example.AuthServiceApplication.controller;


import com.example.AuthServiceApplication.dto.request.LoginRequest;
import com.example.AuthServiceApplication.dto.request.VerifyOtpRequest;
import com.example.AuthServiceApplication.dto.response.ApiResponse;
import com.example.AuthServiceApplication.dto.response.VerifyOtpResponse;
import com.example.AuthServiceApplication.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse login(@RequestBody LoginRequest request) {

        String message = authService.login(request.getMobileNumber());

        return new ApiResponse(message);
    }


    @PostMapping("/verify-otp")
    public VerifyOtpResponse verifyOtp(
            @RequestBody VerifyOtpRequest request) {

        String token = authService.verifyOtp(
                request.getMobileNumber(),
                request.getOtp()
        );

        return new VerifyOtpResponse(
                "OTP Verified Successfully",
                token
        );
    }

}