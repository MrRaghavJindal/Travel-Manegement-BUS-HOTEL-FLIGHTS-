package com.example.request_management.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestResponseDTO {
    private Long userId;
    private Long approveId;
    private String hotelStatus;
    private String flightStatus;
    private String busStatus;
    private String requestStatus;
}
