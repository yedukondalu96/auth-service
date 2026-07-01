package com.example.AuthServiceApplication.service.impl;

import com.example.AuthServiceApplication.entity.OtpVerification;
import com.example.AuthServiceApplication.repository.OtpRepository;
import com.example.AuthServiceApplication.security.JwtUtil;
import com.example.AuthServiceApplication.service.AuthService;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final OtpRepository otpRepository;
    private final JwtUtil jwtUtil;

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;

    @Override
    @Transactional
    public String login(String mobileNumber) {

        try {

            // Delete old OTP
            otpRepository.deleteByMobileNumber(mobileNumber);

            // Generate 6 digit OTP
            String otp = String.valueOf(
                    100000 + new Random().nextInt(900000)
            );

            // Save OTP
            OtpVerification otpVerification =
                    new OtpVerification();

            otpVerification.setMobileNumber(mobileNumber);
            otpVerification.setOtp(otp);

            otpRepository.save(otpVerification);

            // Send SMS using Twilio
            Message.creator(
                    new PhoneNumber(mobileNumber),
                    new PhoneNumber(twilioPhoneNumber),
                    "Your OTP is : " + otp
            ).create();

            System.out.println("OTP Sent : " + otp);

            return "OTP Sent Successfully";

        } catch (Exception e) {

            e.printStackTrace();

            return "Failed to send OTP : " + e.getMessage();
        }
    }

    @Override
    @Transactional
    public String verifyOtp(String mobileNumber, String otp) {

        Optional<OtpVerification> otpData =
                otpRepository.findByMobileNumber(mobileNumber);

        if (otpData.isEmpty()) {
            return "OTP Not Found";
        }

        if (otpData.get().getOtp().equals(otp)) {

            // Generate JWT Token
            String token =
                    jwtUtil.generateToken(mobileNumber);

            System.out.println("JWT Token : " + token);

            // Delete OTP after successful verification
            otpRepository.deleteByMobileNumber(mobileNumber);

            return token;
        }

        return "Invalid OTP";
    }
}

