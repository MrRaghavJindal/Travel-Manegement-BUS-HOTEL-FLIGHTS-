package com.example.request_management.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sub_request_table")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;   // hotel, flight, bus
    private String status; // PENDING or APPROVED

    @ManyToOne
    @JoinColumn(name = "approve_id", nullable = false)
    private Request request;

}
