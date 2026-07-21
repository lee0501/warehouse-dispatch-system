package com.example.warehouse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.warehouse.entity.PackageEntity;
import com.example.warehouse.service.PackageService;

@RestController
public class PackageController {

    private final PackageService service;

    public PackageController(
            PackageService service
    ) {
        this.service = service;
    }

    @GetMapping("/api/packages")
    public List<PackageEntity> getPackages() {

        return service.getAllPackages();

    }
}