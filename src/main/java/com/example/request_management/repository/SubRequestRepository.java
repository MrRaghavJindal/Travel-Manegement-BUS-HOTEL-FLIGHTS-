package com.example.request_management.repository;

import com.example.request_management.model.SubRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubRequestRepository extends JpaRepository<SubRequest, Long> {
    List<SubRequest> findByRequest_ApproveId(Long approveId);
}
