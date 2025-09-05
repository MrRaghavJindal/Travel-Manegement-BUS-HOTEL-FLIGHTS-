package com.example.request_management.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "request_table")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long approveId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String status; // PENDING or APPROVED

    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL)
    private List<SubRequest> subRequests;

}
