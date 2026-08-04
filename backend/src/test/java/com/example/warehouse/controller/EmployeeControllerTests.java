package com.example.warehouse.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldFindEmployeeByEmployeeId() throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
                        .param("employeeId", "E12345")
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.employeeId").value("E12345"))
        .andExpect(jsonPath("$.employeeEngName").value("Amy Chen"))
        .andExpect(jsonPath("$.employeeChName").value("陳小美"))
        .andExpect(jsonPath("$.department").value("資訊部"));
    }

    @Test
    void shouldIgnoreEmployeeIdCase() throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
                        .param("employeeId", "e12345")
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.employeeId").value("E12345"));
    }

    @Test //中文名
    void shouldFindEmployeeByEmployeeName() throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
                        .param("employeeName", "陳小美")
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.employeeId").value("E12345"))
        .andExpect(jsonPath("$.employeeChName").value("陳小美"));
    }

    @Test //英文名
    void shouldFindEmployeeByEnglishNameIgnoringCase() throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
                        .param("employeeName", "amy chen")
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.employeeId").value("E12345"))
        .andExpect(
                jsonPath("$.employeeEngName")
                        .value("Amy Chen")
        );
}

    @Test
    void shouldFindEmployeeWhenBothCriteriaMatch() throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
                        .param("employeeId", "E12345")
                        .param("employeeName", "陳小美")
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.employeeId").value("E12345"));
    }

    @Test
    void shouldReturnNotFoundWhenCriteriaDoNotMatchSameEmployee()
            throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
                        .param("employeeId", "E12345")
                        .param("employeeName", "王小里")
        )
        .andExpect(status().isNotFound())
        .andExpect(
                jsonPath("$.code")
                        .value("EMPLOYEE_NOT_FOUND")
        );
    }

    @Test
    void shouldReturnNotFoundWhenEmployeeDoesNotExist()
            throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
                        .param("employeeId", "E99999")
        )
        .andExpect(status().isNotFound())
        .andExpect(
                jsonPath("$.code")
                        .value("EMPLOYEE_NOT_FOUND")
        )
        .andExpect(
                jsonPath("$.message")
                        .value("Employee not found")
        );
    }

    @Test
    void shouldReturnBadRequestWhenCriteriaAreMissing()
            throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
        )
        .andExpect(status().isBadRequest())
        .andExpect(
                jsonPath("$.code")
                        .value("INVALID_SEARCH_CRITERIA")
        )
        .andExpect(
                jsonPath("$.message")
                        .value(
                                "Employee ID or employee name is required"
                        )
        );
    }

    @Test
    void shouldReturnBadRequestWhenCriteriaContainOnlySpaces()
            throws Exception {
        mockMvc.perform(
                get("/api/employees/search")
                        .param("employeeId", "   ")
                        .param("employeeName", "   ")
        )
        .andExpect(status().isBadRequest())
        .andExpect(
                jsonPath("$.code")
                        .value("INVALID_SEARCH_CRITERIA")
        );
    }
}