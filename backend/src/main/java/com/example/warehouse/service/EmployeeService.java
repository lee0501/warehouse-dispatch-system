package com.example.warehouse.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.example.warehouse.dto.EmployeeResponse;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class EmployeeService {

    private final List<EmployeeResponse> employees; //員工清單建立後不可被換成另一份 List」

    public EmployeeService(ObjectMapper objectMapper) {
        this.employees = loadEmployees(objectMapper); // loadEmployees() 方法會去抓取 data/employees.json 檔案，並將其轉換為 List<EmployeeResponse> 物件，並將其賦值給 employees 變數   
    }

    private List<EmployeeResponse> loadEmployees(
            ObjectMapper objectMapper
    ) {
        ClassPathResource resource =
                new ClassPathResource("data/employees.json"); 

        try (InputStream inputStream = resource.getInputStream()) {
            return objectMapper.readValue( // readValue() 方法會將 JSON 資料轉換為 List<EmployeeResponse> 物件 ,就是擺jaon物件轉換成java清單
                    inputStream,
                    new TypeReference<List<EmployeeResponse>>() {
                    }
            );
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Failed to load employee data",
                    exception
            );
        }
    }

    public Optional<EmployeeResponse> search( //查詢流程 先去抓資料庫的資料，再去做比對用
            String employeeId,
            String employeeName
    ) {
        String normalizedEmployeeId = normalize(employeeId);
        String normalizedEmployeeName = normalize(employeeName);

        return employees.stream()  
                .filter(employee -> // filter() 方法會根據指定的條件過濾員工清單，這裡使用 matchesEmployeeId() 方法來判斷員工編號是否符合條件
                        matchesEmployeeId(
                                employee,
                                normalizedEmployeeId
                        )
                )
                .filter(employee ->
                        matchesEmployeeName(
                                employee,
                                normalizedEmployeeName
                        )
                )
                .findFirst(); // findFirst() 方法會返回符合條件的第一個員工，並將其包裝在 Optional<EmployeeResponse> 物件中返回(可能返回的結果有兩種：有找到/沒有找到)
    }

    private boolean matchesEmployeeId(
            EmployeeResponse employee,
            String employeeId
    ) {
        if (employeeId == null) {
            return true; //空白回傳true，因為沒有指定員工編號，表示不需要過濾員工清單
        }

        return employee.getEmployeeId()
                .equalsIgnoreCase(employeeId); //equalsIgnoreCase() 方法會忽略大小寫的差異，這樣可以確保搜尋結果不受大小寫影響
    }

    private boolean matchesEmployeeName(
            EmployeeResponse employee,
            String employeeName
    ) {
        if (employeeName == null) {
            return true;
        }

        //允許使用中文或英文姓名進行搜尋，並且不區分大小寫
        boolean matchesChineseName =
            employee.getEmployeeChName()
                    .equals(employeeName);

        boolean matchesEnglishName =
            employee.getEmployeeEngName()
                    .equalsIgnoreCase(employeeName);

        //如果輸入的姓名與員工的中文姓名或英文姓名匹配，則返回 true，否則返回 false 
        return matchesChineseName || matchesEnglishName;
    }

    private String normalize(String value) {
        //如果兩個欄位都填則都必須符合上面對應的filter條件
        //但這個方法一次只處理一個字串，不會同時判斷工號和姓名
        //normalize() 方法會將輸入的字串進行標準化處理，去除前後空白，並將空字串轉換為 null，這樣可以統一處理搜尋條件，避免因為空白字串而導致搜尋失敗
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        return value.trim();

        
    }
}