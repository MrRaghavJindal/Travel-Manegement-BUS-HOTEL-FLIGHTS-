package com.example.request_management.controller;

import com.example.request_management.dto.RequestResponseDTO;
import com.example.request_management.service.RequestService;
import com.fasterxml.jackson.databind.JsonNode;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/requests")
public class RequestController {
    private final RequestService requestService;

    public RequestController(RequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping("/create/{userId}")
    public RequestResponseDTO createRequest(@PathVariable Long userId) {
        return requestService.createRequest(userId);
    }

    @PostMapping("/get/{userId}")
    public List<RequestResponseDTO> getUserRequests(@PathVariable Long userId,@RequestBody JsonNode data) {
        return requestService.getRequestsByUser(userId,data.get("page").asInt(), data.get("size").asInt());
    }

    @GetMapping("/getall")
    public List<RequestResponseDTO> getAllRequests() {
        return requestService.getAll();
    }

}
