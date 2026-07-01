package com.example.AuthServiceApplication.service;

import com.example.AuthServiceApplication.dto.request.VisitorRequest;
import com.example.AuthServiceApplication.dto.response.VisitorResponse;

import java.util.List;

public interface VisitorService {

    VisitorResponse createVisitor(VisitorRequest request);

    VisitorResponse getVisitor(Long id);

    List<VisitorResponse> getAllVisitors();

    VisitorResponse approveVisitor(Long id);

    VisitorResponse rejectVisitor(Long id);

    void deleteVisitor(Long id);
}

