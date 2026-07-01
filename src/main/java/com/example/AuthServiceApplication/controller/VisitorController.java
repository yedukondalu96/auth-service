package com.example.AuthServiceApplication.controller;


import com.example.AuthServiceApplication.dto.request.VisitorRequest;
import com.example.AuthServiceApplication.dto.response.VisitorResponse;
import com.example.AuthServiceApplication.service.VisitorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visitors")
@RequiredArgsConstructor
public class VisitorController {

    private final VisitorService visitorService;

    @PostMapping
    public VisitorResponse createVisitor(
            @RequestBody VisitorRequest request) {

        return visitorService.createVisitor(request);
    }

    @GetMapping("/{id}")
    public VisitorResponse getVisitor(
            @PathVariable Long id) {

        return visitorService.getVisitor(id);
    }

    @GetMapping
    public List<VisitorResponse> getAllVisitors() {

        return visitorService.getAllVisitors();
    }

    @PutMapping("/{id}/approve")
    public VisitorResponse approveVisitor(
            @PathVariable Long id) {

        return visitorService.approveVisitor(id);
    }

    @PutMapping("/{id}/reject")
    public VisitorResponse rejectVisitor(
            @PathVariable Long id) {

        return visitorService.rejectVisitor(id);
    }

    @DeleteMapping("/{id}")
    public String deleteVisitor(
            @PathVariable Long id) {

        visitorService.deleteVisitor(id);

        return "Visitor Deleted Successfully";
    }
}

