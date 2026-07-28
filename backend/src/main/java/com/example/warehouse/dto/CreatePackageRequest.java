package com.example.warehouse.dto; //declare this attributed belong to dto package

import jakarta.validation.constraints.NotBlank; // 引入「字串不可為空白」驗證
import jakarta.validation.constraints.NotNull;  // 引入「資料不可為 null」驗證
import jakarta.validation.constraints.Positive; // 引入「數字必須大於 0」驗證

public class CreatePackageRequest { //宣告一個公開的類別，用來接收新增的包裹的json資料
//假設有三個欄位 packageCode（字串） itemName（字串） quantity(整數)
//以下參數都宣告為private, 因為是“接收”要避免可以被隨意的更動 （物件內部欄位不讓其他類別直接操作）
@NotBlank
private String packageCode ; //存入當前新增進來的包裹編號

@NotBlank
private String itemName ; //存入當前的包裹內容物名稱

@NotNull //can't be null, can't be nothing input
@Positive // can't be negative and must be greater than 0
private Integer quantity; //存當前包裹數量

//以下開始執行抓值 從其他資料表抓上面參數的資訊進來 use 'public'(因為用外部資料來寫入 有更動的行為訴求)
//當需要把資料放回物件，並且無需回傳結果  use 'publiic void'
//return 的意思是需要回傳當前的結果
//上面三個參數得到他們資訊分別的action為：first 'get' and 'return' ,after 'set' in 'this' current object

//packageCode
public String getPackageCode(){
    return packageCode; //return current packageCode
}

public void setPackageCode(String packageCode){ //回傳用'public void' 執行set的動作，要放回去一開始宣告的’String packageCode‘）
    this.packageCode = packageCode; //當前的（前面return 回來的packageCode值 指定回去一開始宣告的 packageCode參數）
}

//itemName
public String getItemName(){
    return itemName;
}

public void setItemName(String itemName){
    this.itemName = itemName;
}

//quantity
public Integer getQuantity(){
    return quantity;
}

public void setQuantity(Integer quantity){
    this.quantity = quantity;
}
}