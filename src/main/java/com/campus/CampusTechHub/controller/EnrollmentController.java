package com.campus.CampusTechHub.controller;

import com.campus.CampusTechHub.dto.EnrollmentResponse;
import com.campus.CampusTechHub.dto.UserResponse;
import com.campus.CampusTechHub.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/workshops/{workshopId}/enroll")
    public ResponseEntity<EnrollmentResponse> enroll(
            @PathVariable Long workshopId,
            Principal principal
    ) {
        EnrollmentResponse response = enrollmentService.enroll(
                workshopId,
                principal.getName()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/workshops/{workshopId}/enroll")
    public ResponseEntity<Void> cancel(
            @PathVariable Long workshopId,
            Principal principal
    ) {
        enrollmentService.cancel(workshopId, principal.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/enrollments/my")
    public ResponseEntity<List<EnrollmentResponse>> findMyEnrollments(
            Principal principal
    ) {
        return ResponseEntity.ok(
                enrollmentService.findMyEnrollments(principal.getName())
        );
    }

    @GetMapping("/workshops/{workshopId}/enrollments")
    public ResponseEntity<List<UserResponse>> findAttendees(
            @PathVariable Long workshopId
    ) {
        return ResponseEntity.ok(
                enrollmentService.findAttendees(workshopId)
        );
    }
}

