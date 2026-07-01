package com.example.AuthServiceApplication.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VisitorResponse {

    private Long id;

    private String visitorName;

    private String mobileNumber;

    private String purpose;

    private String hostName;

    private String status;
}

