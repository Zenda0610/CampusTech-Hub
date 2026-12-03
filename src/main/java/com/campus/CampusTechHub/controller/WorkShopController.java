package com.campus.CampusTechHub.controller;

import com.campus.CampusTechHub.dto.WorkShopResponse;
import com.campus.CampusTechHub.service.WorkShopService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}