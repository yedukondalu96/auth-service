package com.example.AuthServiceApplication.dto.request;

import lombok.Data;

@Data
public class VisitorRequest {

    private String visitorName;

    private String mobileNumber;

    private String purpose;

    private String hostName;
}

