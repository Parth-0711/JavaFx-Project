// package com.storm.model;

// public class PharmaModel {
//     private  String S_No;
//     private  String Medicine_Name;
//     private  String  Batch_ID;
//     private  String  Expiry_date;
//     private  String  Quantity;
//     private  String  Price;
//     private  String  Status;
//     public  String getS_No() {
//         return S_No;
//     }
//     public static void setS_No(String s_No) {
//         S_No = s_No;
//     }
//     public static String getMedicine_Name() {
//         return Medicine_Name;
//     }
//     public static void setMedicine_Name(String medicine_Name) {
//         Medicine_Name = medicine_Name;
//     }
//     public static String getBatch_ID() {
//         return Batch_ID;
//     }
//     public static void setBatch_ID(String batch_ID) {
//         Batch_ID = batch_ID;
//     }
//     public static String getExpiry_date() {
//         return Expiry_date;
//     }
//     public static void setExpiry_date(String expiry_date) {
//         Expiry_date = expiry_date;
//     }
//     public static String getQuantity() {
//         return Quantity;
//     }
//     public static void setQuantity(String quantity) {
//         Quantity = quantity;
//     }
//     public static String getPrice() {
//         return Price;
//     }
//     public static void setPrice(String price) {
//         Price = price;
//     }
//     public static String getStatus() {
//         return Status;
//     }
//     public static void setStatus(String status) {
//         Status = status;
//     }

// }






package com.storm.model;

public class PharmaModel {
    private String S_No;
    private String Medicine_Name;
    private String Batch_ID;
    private String Expiry_date;
    private String Quantity;
    private String Price;
    private String Status;

    // 🔹 Required no-arg constructor for Firebase
    public PharmaModel() {}

    public String getS_No() {
        return S_No;
    }

    public void setS_No(String s_No) {
        S_No = s_No;
    }

    public String getMedicine_Name() {
        return Medicine_Name;
    }

    public void setMedicine_Name(String medicine_Name) {
        Medicine_Name = medicine_Name;
    }

    public String getBatch_ID() {
        return Batch_ID;
    }

    public void setBatch_ID(String batch_ID) {
        Batch_ID = batch_ID;
    }

    public String getExpiry_date() {
        return Expiry_date;
    }

    public void setExpiry_date(String expiry_date) {
        Expiry_date = expiry_date;
    }

    public String getQuantity() {
        return Quantity;
    }

    public void setQuantity(String quantity) {
        Quantity = quantity;
    }

    public String getPrice() {
        return Price;
    }

    public void setPrice(String price) {
        Price = price;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }
}
