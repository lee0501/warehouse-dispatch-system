package com.example.warehouse.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.warehouse.dto.EmployeeResponse;
import com.example.warehouse.dto.ErrorResponse;
import com.example.warehouse.service.EmployeeService;

@RestController
public class EmployeeController { //controller負責接收處理http request

    private final EmployeeService employeeService; //呼叫EmployeeSservice.java 去跑輸入進來資訊的驗證條件

    public EmployeeController(  //controller接到的request會去呼叫service去做處理，service會去呼叫repository去做資料庫的操作
            EmployeeService employeeService
    ) {
        this.employeeService = employeeService;
    }

    //GET
    @GetMapping("/api/employees/search")
    public ResponseEntity<Object> searchEmployee(
            @RequestParam(required = false) //預設沒有輸入，如果有會直接射入夾帶傳送 例如：employeeId = "E12345"
            String employeeId,

            @RequestParam(required = false)
            String employeeName
    ) {
        if (!hasText(employeeId) && !hasText(employeeName)) { //檢查兩個欄位是否都沒有被輸入內容,整體概念等同於「工號跟姓名不可以同時為空」做搜尋
            //! 表示反轉 ，所以上一行概念是「其實沒有工號也沒有名字」所以下一行先做的是錯誤訊息要回傳什麼
            ErrorResponse error = new ErrorResponse(    //對應dto/ErrorResponse.java，建立一個錯誤訊息的物件，並將錯誤訊息內容放入
                    "INVALID_SEARCH_CRITERIA",
                    "Employee ID or employee name is required"
            );

            return ResponseEntity //回傳400 BAD_REQUEST，並回傳錯誤訊息(上面的'messsage'欄位內容)
                    .status(HttpStatus.BAD_REQUEST) //HttpStatus 是 Spring 提供的 enum，裡面已經定義常用 HTTP 狀態
                    .body(error);
        }
        //這裡才是有資訊的話要回傳的格式標準
        return employeeService //至少有輸入一個
                .search(employeeId, employeeName)
                .<ResponseEntity<Object>>map(employee ->
                        ResponseEntity.ok(employee) //如果有找到符合條件的員工，回傳200 OK，並回傳該員工的資訊
                )
                .orElseGet(() -> { //有輸入（欄位不為空）但沒有找到對應的員工，回傳404 NOT_FOUND，並回傳錯誤訊息
                    ErrorResponse error = new ErrorResponse(
                            "EMPLOYEE_NOT_FOUND",
                            "Employee not found"
                    );

                    return ResponseEntity
                            .status(HttpStatus.NOT_FOUND) //404 NOT_FOUND
                            .body(error);
                });
    }

    private boolean hasText(String value) { //只判斷這個字串是否真的含有文字，用boolean回傳 只有true/false兩個可能
        return value != null && !value.trim().isEmpty(); // != null 判斷字串是否為 null，trim() 去除前後空白，isEmpty() 判斷字串是否為空字串
    }
}