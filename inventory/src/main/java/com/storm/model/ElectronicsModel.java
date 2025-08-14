// package com.storm.model;

// public class ElectronicsModel {
//     private static String  S_No;
//     private static String  ItemE_Name;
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
//     public static String getItemE_Name() {
//         return ItemE_Name;
//     }
//     public static void setItemE_Name(String itemE_Name) {
//         ItemE_Name = itemE_Name;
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

public class ElectronicsModel {
    private String S_No;
    private String ItemE_Name;
    private String Batch_ID;
    private String Quantity;
    private String Price;
    private String Status;

    // 🔹 Firestore requires a public no-arg constructor
    public ElectronicsModel() {}

    // 🔹 Getters and Setters
    public String getS_No() {
        return S_No;
    }

    public void setS_No(String s_No) {
        S_No = s_No;
    }

    public String getItemE_Name() {
        return ItemE_Name;
    }

    public void setItemE_Name(String ItemE_Name) {
        ItemE_Name = ItemE_Name;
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