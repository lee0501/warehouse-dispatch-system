package com.example.warehouse.service; //這個類別屬於 com.example.warehouse.service package ，對應檔案位置

import java.util.List; //引入List（用於表現有順序性的資料） 因為要用到這個行別

import org.springframework.stereotype.Service; //這個檔案需要使用 Spring 提供的 @Service annotation

import com.example.warehouse.entity.PackageEntity; //PackageEntity跟此檔PackageService位於不同package，要透過import才可以直接做使用
import com.example.warehouse.repository.PackageRepository; //一樣是位於不同的package,要透過import才可以互相使用

@Service //上面import過,意思為請 Spring 在啟動時建立並管理一個 PackageService 物件
public class PackageService { // def a public class named PackageService 

    private final PackageRepository repository; // 透過Repository操作db,非透過service
    //private(只有 PackageService 內部能直接使) final(完成賦值後不能再換成其他 Repository) PackageRepository(欄位型別) repository(欄位名稱);

    public PackageService(
            PackageRepository repository //這是 PackageService 的建構子,Spring 建立 PackageService 時，會先找到一個 PackageRepository 物件，再傳入這個建構子
    ) {
        this.repository = repository; //save to current PackageService Object
    }

    public List<PackageEntity> getAllPackages() { //查詢

        return repository.findAll(); //回傳值是一個清單，而且清單裡的每一筆都是 PackageEntity

    }

    public PackageEntity createPackage( //宣告建立包裹的方法，完成會回傳PackageEntity
    //宣三個必要參數 讓PackageEntity知道他需要收哪些資料
        String packageCode,
        String itemName,
        Integer quantity
    ){
        //PackageEntity(型別/資料型態)（概念跟String,Integer一樣） packageEntity（變數名稱） = new PackageEntity（新物件）
        PackageEntity packageEntity = new PackageEntity( //據收到的資料建立新的 Entity 物件
        //列出需要傳入的參數資料 無序再次宣告型態 在前面收資料時候已經宣告過了
        packageCode,
        itemName,
        quantity
        );

        return repository.save(packageEntity); //將 Entity 交給 Repository 儲存，並回傳儲存結果
    }

}