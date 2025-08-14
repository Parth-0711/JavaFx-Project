// package com.storm.model;

// public class ClothingModel {
//     private static String  S_No;
//     private static String  Colths_Name;
//     private static String  Batch_ID;
//     private static String  Quantity;
//     private static String  Price;
//     private static String  Status;
//     public static String getS_No() {
//         return S_No;
//     }
//     public static void setS_No(String s_No) {
//         S_No = s_No;
//     }
//     public static String getColths_Name() {
//         return Colths_Name;
//     }
//     public static void setColths_Name(String colths_Name) {
//         Colths_Name = colths_Name;
//     }
//     public static String getBatch_ID() {
//         return Batch_ID;
//     }
//     public static void setBatch_ID(String batch_ID) {
//         Batch_ID = batch_ID;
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

public class ClothingModel {
    private String S_No;
    private String Colths_Name;
    private String Batch_ID;
    private String Quantity;
    private String Price;
    private String Status;

    // 🔹 Firestore requires a public no-arg constructor
    public ClothingModel() {}

    // 🔹 Getters and Setters
    public String getS_No() {
        return S_No;
    }

    public void setS_No(String s_No) {
        S_No = s_No;
    }

    public String getColths_Name() {
        return Colths_Name;
    }

    public void setColths_Name(String colths_Name) {
        Colths_Name = colths_Name;
    }

    public String getBatch_ID() {
        return Batch_ID;
    }

    public void setBatch_ID(String batch_ID) {
        Batch_ID = batch_ID;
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

