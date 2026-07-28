package com.example.warehouse.controller; // 這個測試類別屬於 controller package

import static org.junit.jupiter.api.Assertions.assertEquals; // 比較實際結果與預期結果
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post; // 建立模擬 POST 請求
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath; // 檢查回傳 JSON 中的欄位
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status; // 檢查 HTTP Status

import org.junit.jupiter.api.BeforeEach; // 讓方法在每個測試開始前執行
import org.junit.jupiter.api.Test; // 標記這是一個測試方法

import org.springframework.beans.factory.annotation.Autowired; // 請 Spring 提供已建立的物件
import org.springframework.boot.test.context.SpringBootTest; // 啟動完整的 Spring Boot 測試環境
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc; // 建立 MockMvc 測試工具
import org.springframework.http.MediaType; // 提供 application/json 這類資料格式
import org.springframework.test.web.servlet.MockMvc; // 模擬 HTTP 請求，不必真的啟動 8080

import com.example.warehouse.repository.PackageRepository; // 測試前用來清空 Package 資料

@SpringBootTest // 載入 Controller、Service、Repository、H2 等完整環境
@AutoConfigureMockMvc // 請 Spring 建立 MockMvc，讓測試可以模擬 HTTP Request
class PackageControllerTests { // 宣告 Package Controller 的測試類別

    @Autowired // 從 Spring 測試環境取得 MockMvc 物件
    private MockMvc mockMvc; // 用來模擬 curl 發送 HTTP Request

    @Autowired // 從 Spring 測試環境取得 PackageRepository
    private PackageRepository repository; // 用來控制測試資料庫中的 Package 資料

    @BeforeEach // 每一個 @Test 執行前，先執行這個方法
    void cleanDatabase() { // 宣告清理測試資料的方法
        repository.deleteAll(); // 刪除測試資料，避免其他測試影響本次結果
    }

    @Test // 告訴 JUnit：下面是一個需要執行的測試
    void shouldCreatePackageWhenRequestIsValid() throws Exception {
        // 方法名稱描述預期行為：Request 正確時，應該成功建立 Package

        String requestJson = """
                {
                  "packageCode": "PKG-001",
                  "itemName": "Scanner Device",
                  "quantity": 10
                }
                """; // 準備要放進 HTTP Request Body 的 JSON 字串

        mockMvc.perform( // 開始模擬一次 HTTP Request
                post("/api/packages") // 使用 POST 方法呼叫 /api/packages
                        .contentType(MediaType.APPLICATION_JSON) // 告訴 Controller 內容是 JSON
                        .content(requestJson) // 將上面準備的 JSON 放入 Request Body
        )
        .andExpect(status().isCreated()) // 預期 HTTP Status 是 201 Created
        .andExpect(jsonPath("$.id").isNumber()) // 預期回傳 JSON 有數字型態的 id
        .andExpect(jsonPath("$.packageCode").value("PKG-001")) // 預期包裹編號正確
        .andExpect(jsonPath("$.itemName").value("Scanner Device")) // 預期品項名稱正確
        .andExpect(jsonPath("$.quantity").value(10)); // 預期數量正確
    }

    @Test // 告訴 JUnit 這是另一個獨立測試
    void shouldRejectPackageWhenRequestIsInvalid() throws Exception {
    // 方法名稱：當 Request 不符合規則時，應拒絕建立 Package

        String requestJson = """
                {
                "packageCode": "",
                "itemName": "Scanner Device",
                "quantity": -1
                }
                """; // 準備一份故意違反驗證規則的 JSON

        mockMvc.perform( // 模擬一次 HTTP Request
                post("/api/packages") // 使用 POST 呼叫新增包裹 API
                        .contentType(MediaType.APPLICATION_JSON) // Request Body 格式是 JSON
                        .content(requestJson) // 放入錯誤的 JSON
        )
        .andExpect(status().isBadRequest()); // 預期 Spring 回傳 HTTP 400

        assertEquals( // 比較預期值和實際值
                0, // 預期資料庫筆數為 0
                repository.count() // 實際查詢 packages 資料表的資料筆數
        );
    }
}