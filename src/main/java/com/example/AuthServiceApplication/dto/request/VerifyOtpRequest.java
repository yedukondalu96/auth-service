package com.example.AuthServiceApplication.dto.request;

import lombok.Data;

@Data
public class VerifyOtpRequest {

    private String mobileNumber;
    private String otp;
}
