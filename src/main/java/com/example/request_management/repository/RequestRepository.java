package com.example.request_management.repository;
import com.example.request_management.model.Request;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;


public interface RequestRepository extends JpaRepository<Request, Long> {
    List<Request> findByUser_UserId(Long userId,Pageable pageable);

       @Query("SELECT DISTINCT r FROM Request r " +
       "JOIN FETCH r.subRequests sr " +
       "JOIN r.user u " +
       "WHERE u.departmentId = :departmentId")
List<Request> findAllRequestsByDepartmentId(@Param("departmentId") String departmentId,Pageable pageable);

@Query("SELECT r FROM Request r WHERE r.user.userId = :userId AND r.status = :status")
Optional<Request> findPendingRequest(@Param("userId") Long userId, @Param("status") String status);


    // List<Request> findAllRequestsByDepartmentId(@Param("departmentId") String departmentId);
}
