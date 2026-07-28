package com.example.warehouse.repository;

import com.example.warehouse.entity.PackageEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PackageRepository
        extends JpaRepository<PackageEntity, Long> {

}