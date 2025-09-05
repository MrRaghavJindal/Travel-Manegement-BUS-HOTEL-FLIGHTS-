package com.example.request_management.service;

import com.example.request_management.model.Request;
import com.example.request_management.model.SubRequest;
import com.example.request_management.repository.RequestRepository;
import com.example.request_management.repository.SubRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubRequestService {
    private final SubRequestRepository subRequestRepository;
    private final RequestRepository requestRepository;

    public SubRequestService(SubRequestRepository subRequestRepository,
                             RequestRepository requestRepository) {
        this.subRequestRepository = subRequestRepository;
        this.requestRepository = requestRepository;
    }

    public SubRequest updateStatus(Long subRequestId, String status) {
        SubRequest sr = subRequestRepository.findById(subRequestId)
                .orElseThrow(() -> new RuntimeException("SubRequest not found"));

        sr.setStatus(status);
        sr = subRequestRepository.save(sr);

        // check if all subrequests are approved
        List<SubRequest> subRequests = subRequestRepository.findByRequest_ApproveId(sr.getRequest().getApproveId());
        boolean allApproved = subRequests.stream().allMatch(s -> s.getStatus().equalsIgnoreCase("APPROVED"));

        if (allApproved) {
            Request req = sr.getRequest();
            req.setStatus("APPROVED");
            requestRepository.save(req);
        }

        return sr;
    }
}
