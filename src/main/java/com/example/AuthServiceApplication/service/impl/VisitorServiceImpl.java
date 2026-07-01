package com.example.AuthServiceApplication.service.impl;

import com.example.AuthServiceApplication.dto.request.VisitorRequest;
import com.example.AuthServiceApplication.dto.response.VisitorResponse;
import com.example.AuthServiceApplication.entity.Visitor;
import com.example.AuthServiceApplication.repository.VisitorRepository;
import com.example.AuthServiceApplication.service.VisitorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VisitorServiceImpl implements VisitorService {

    private final VisitorRepository visitorRepository;

    @Override
    public VisitorResponse createVisitor(VisitorRequest request) {

        Visitor visitor = new Visitor();

        visitor.setVisitorName(request.getVisitorName());
        visitor.setMobileNumber(request.getMobileNumber());
        visitor.setPurpose(request.getPurpose());
        visitor.setHostName(request.getHostName());
        visitor.setStatus("PENDING");
        visitor.setVisitTime(LocalDateTime.now());

        visitor = visitorRepository.save(visitor);

        return mapToResponse(visitor);
    }

    @Override
    public VisitorResponse getVisitor(Long id) {

        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Visitor Not Found"));

        return mapToResponse(visitor);
    }

    @Override
    public List<VisitorResponse> getAllVisitors() {

        return visitorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VisitorResponse approveVisitor(Long id) {

        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Visitor Not Found"));

        visitor.setStatus("APPROVED");

        return mapToResponse(visitorRepository.save(visitor));
    }

    @Override
    public VisitorResponse rejectVisitor(Long id) {

        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Visitor Not Found"));

        visitor.setStatus("REJECTED");

        return mapToResponse(visitorRepository.save(visitor));
    }

    @Override
    public void deleteVisitor(Long id) {

        visitorRepository.deleteById(id);
    }

    private VisitorResponse mapToResponse(Visitor visitor) {

        return new VisitorResponse(
                visitor.getId(),
                visitor.getVisitorName(),
                visitor.getMobileNumber(),
                visitor.getPurpose(),
                visitor.getHostName(),
                visitor.getStatus()
        );
    }
}

