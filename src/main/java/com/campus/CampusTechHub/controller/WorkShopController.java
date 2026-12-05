package com.campus.CampusTechHub.controller;

import com.campus.CampusTechHub.dto.WorkShopRequest;
import com.campus.CampusTechHub.dto.WorkShopResponse;
import com.campus.CampusTechHub.dto.WorkShopStatusRequest;
import com.campus.CampusTechHub.entity.WorkShopStatus;
import com.campus.CampusTechHub.service.WorkShopService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/workshops")
public class WorkShopController {

    private final WorkShopService workShopService;

    public WorkShopController(WorkShopService workShopService) {
        this.workShopService = workShopService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkShopResponse> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(workShopService.getById(id));
    }
    @GetMapping
    public ResponseEntity<List<WorkShopResponse>> findAll(
            @RequestParam(required = false) WorkShopStatus status,
            @RequestParam(required = false) String category
    ) {
        return ResponseEntity.ok(workShopService.findAll(status, category));
    }

    @PostMapping
    public ResponseEntity<WorkShopResponse> create(
            @Valid @RequestBody WorkShopRequest request
    ) {
        WorkShopResponse response = workShopService.create(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkShopResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody WorkShopRequest request
    ) {
        return ResponseEntity.ok(workShopService.update(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<WorkShopResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody WorkShopStatusRequest request
    ) {
        return ResponseEntity.ok(
                workShopService.updateStatus(id, request.status())
        );
    }
}
