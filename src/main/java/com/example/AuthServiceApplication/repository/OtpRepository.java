package com.example.AuthServiceApplication.repository;

import com.example.AuthServiceApplication.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpVerification, Long> {

    Optional<OtpVerification> findByMobileNumber(String mobileNumber);

    @Modifying
    @Transactional
    void deleteByMobileNumber(String mobileNumber);
}

