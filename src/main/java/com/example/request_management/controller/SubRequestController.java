package com.example.request_management.controller;

import com.example.request_management.model.SubRequest;
import com.example.request_management.service.SubRequestService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subrequests")
public class SubRequestController {
    private final SubRequestService subRequestService;

    public SubRequestController(SubRequestService subRequestService) {
        this.subRequestService = subRequestService;
    }

    @PutMapping("/{id}")
    public SubRequest updateStatus(@PathVariable Long id, @RequestParam String status) {
        return subRequestService.updateStatus(id, status);
    }
}
