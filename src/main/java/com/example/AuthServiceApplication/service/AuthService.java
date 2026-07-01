package com.example.AuthServiceApplication.service;

public interface AuthService {

    String login(String mobileNumber);

    String verifyOtp(String mobileNumber, String otp);
}


