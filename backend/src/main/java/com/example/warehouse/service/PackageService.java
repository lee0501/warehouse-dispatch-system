package com.example.warehouse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.warehouse.entity.PackageEntity;
import com.example.warehouse.repository.PackageRepository;

@Service
public class PackageService {

    private final PackageRepository repository;

    public PackageService(
            PackageRepository repository
    ) {
        this.repository = repository;
    }

    public List<PackageEntity> getAllPackages() {

        return repository.findAll();

    }
}