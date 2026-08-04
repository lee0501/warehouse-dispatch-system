package com.example.warehouse.dto;

public class EmployeeResponse { //建立空object,會去產生一個完整的user object, include info 在下面

    //宣告欄位（必須跟資料庫欄位名稱一致）
    private String employeeId;
    private String employeeEngName;
    private String employeeChName;
    private String department;

    public EmployeeResponse() { //建立空的建構子，因為要去抓資料庫的資料，會先抓到空的object，再去抓資料庫的資料
    }
    // diff in two types : 建立物件時，是否必須立刻提供資料
    public EmployeeResponse( //建立有參數的建構子，因為要去抓資料庫的資料，會先抓到空的object，再去抓資料庫的資料
            String employeeId,
            String employeeEngName,
            String employeeChName,
            String department
    ) {
        this.employeeId = employeeId;
        this.employeeEngName = employeeEngName;
        this.employeeChName = employeeChName;
        this.department = department;
    }

    // get: 拿資料
    // set: 把讀到的 JSON 資料寫入 Java 物件

    public String getEmployeeId() { 
        return employeeId;
    }

    public void setEmployeeId(String employeeId) { 
        this.employeeId = employeeId;
    }

    public String getEmployeeEngName() {
        return employeeEngName;
    }

    public void setEmployeeEngName(String employeeEngName) {
        this.employeeEngName = employeeEngName;
    }

    public String getEmployeeChName() {
        return employeeChName;
    }

    public void setEmployeeChName(String employeeChName) {
        this.employeeChName = employeeChName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}