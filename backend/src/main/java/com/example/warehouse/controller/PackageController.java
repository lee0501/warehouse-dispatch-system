package com.example.warehouse.controller;

import org.springframework.http.HttpStatus; // 提供 HTTP 狀態，例如 201 Created
import org.springframework.web.bind.annotation.PostMapping; // 讓方法接收 POST 請求
import org.springframework.web.bind.annotation.RequestBody; // 讀取 HTTP Body 裡的 JSON
import org.springframework.web.bind.annotation.ResponseStatus; // 指定成功時的 HTTP 狀態

import com.example.warehouse.dto.CreatePackageRequest; // 使用剛建立的 DTO

import jakarta.validation.Valid; // 啟動 DTO 欄位上的驗證規則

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

    @PostMapping("/api/packages") //收到POST /api/packages食藥去執行以下代碼方法
    @ResponseStatus(HttpStatus.CREATED)//when successed return 201 Created
    public PackageEntity createPackage( //宣告方法但最後完成回傳建立的 PackageEntity
        @Valid //執行之前加入的條件（@Notblank,@NotNull,@Positive)
        @RequestBody // transform HTTP Body JSON into Java Object
        CreatePackageRequest request //用request變數去保存轉換之後的DTO    
    ){
        return service.createPackage( //存進來
            request.getPackageCode(),
            request.getItemName(),
            request.getQuantity()
            );
    }
}