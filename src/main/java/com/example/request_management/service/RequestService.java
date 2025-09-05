package com.example.request_management.service;

import com.example.request_management.dto.RequestResponseDTO;
import com.example.request_management.model.Request;
import com.example.request_management.model.SubRequest;
import com.example.request_management.model.User;
import com.example.request_management.repository.RequestRepository;
import com.example.request_management.repository.UserRepository;
import com.example.request_management.repository.SubRequestRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

import java.util.DuplicateFormatFlagsException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RequestService {
    private final RequestRepository requestRepository;
    private final SubRequestRepository subRequestRepository;
    private final UserService userService;
    private final UserRepository userRepository;



    public RequestService(RequestRepository requestRepository,
                          SubRequestRepository subRequestRepository,
                          UserService userService,
                          UserRepository userRepository) {
        this.requestRepository = requestRepository;
        this.subRequestRepository = subRequestRepository;
        this.userRepository = userRepository;
        this.userService = userService;
    }

    public RequestResponseDTO createRequest(Long userId) {
        User user = userService.getUser(userId);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        requestRepository.findPendingRequest(userId, "PENDING")
        .ifPresent(r -> { throw new DuplicateFormatFlagsException("Pending request already exists"); });


        // create main request
        Request request = Request.builder()
                .user(user)
                .status("PENDING")
                .build();
        request = requestRepository.save(request);

        // create 3 subrequests
        String[] types = {"hotel", "flight", "bus"};
        for (String type : types) {
            SubRequest sr = SubRequest.builder()
                    .request(request)
                    .type(type)
                    .status("PENDING")
                    .build();
            subRequestRepository.save(sr);
        }

        return buildResponseDTO(request);
    }

    public List<RequestResponseDTO> getRequestsByUser(Long userId, int pageNumber, int pageSize) {
    // fetch user safely using Optional
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Pageable pageable = PageRequest.of(pageNumber, pageSize);

    if (user.getUserType() == User.UserType.SUPERADMIN) {
        System.out.println("Fetching all requests for SUPERADMIN");
        return requestRepository.findAll(pageable)
                .stream()
                .map(this::buildResponseDTO)
                .collect(Collectors.toList());
    }else if (user.getUserType() == User.UserType.DEPARTMENT_HEAD) {
        return requestRepository.findAllRequestsByDepartmentId(user.getDepartmentId(),pageable).stream()
                .map(this::buildResponseDTO)
                .collect(Collectors.toList());
    }else {
        return requestRepository.findByUser_UserId(userId,pageable)
                .stream()
                .map(this::buildResponseDTO)
                .collect(Collectors.toList());
    }
}



    public List<RequestResponseDTO> getAll() {
        return requestRepository.findAll()
                .stream()
                .map(this::buildResponseDTO)
                .collect(Collectors.toList());
    }

    private RequestResponseDTO buildResponseDTO(Request request) {
        List<SubRequest> subRequests = subRequestRepository.findByRequest_ApproveId(request.getApproveId());

        String hotel = getStatus(subRequests, "hotel");
        String flight = getStatus(subRequests, "flight");
        String bus = getStatus(subRequests, "bus");

        return RequestResponseDTO.builder()
                .userId(request.getUser().getUserId())
                .approveId(request.getApproveId())
                .hotelStatus(hotel)
                .flightStatus(flight)
                .busStatus(bus)
                .requestStatus(request.getStatus())
                .build();
    }

    private String getStatus(List<SubRequest> list, String type) {
        return list.stream()
                .filter(sr -> sr.getType().equalsIgnoreCase(type))
                .map(SubRequest::getStatus)
                .findFirst()
                .orElse("PENDING");
    }

    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }
}
