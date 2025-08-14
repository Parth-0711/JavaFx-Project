// package com.storm.model;

// public class GroceryModel {
//     private  String S_No;
//     private  String itemsG_Name;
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
//     public static String getItemsG_Name() {
//         return itemsG_Name;
//     }
//     public static void setItemsG_Name(String itemsG_Name) {
//         GroceryModel.itemsG_Name = itemsG_Name;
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

public class GroceryModel {
    private String S_No;
    private String itemsG_Name;
    private String Batch_ID;
    private String Expiry_date;
    private String Quantity;
    private String Price;
    private String Status;

    // 🔹 Required public no-arg constructor for Firebase
    public GroceryModel() {}

    // 🔹 Getters and Setters (non-static!)
    public String getS_No() {
        return S_No;
    }

    public void setS_No(String s_No) {
        this.S_No = s_No;
    }

    public String getItemsG_Name() {
        return itemsG_Name;
    }

    public void setItemsG_Name(String itemsG_Name) {
        this.itemsG_Name = itemsG_Name;
    }

    public String getBatch_ID() {
        return Batch_ID;
    }

    public void setBatch_ID(String batch_ID) {
        this.Batch_ID = batch_ID;
    }

    public String getExpiry_date() {
        return Expiry_date;
    }

    public void setExpiry_date(String expiry_date) {
        this.Expiry_date = expiry_date;
    }

    public String getQuantity() {
        return Quantity;
    }

    public void setQuantity(String quantity) {
        this.Quantity = quantity;
    }

    public String getPrice() {
        return Price;
    }

    public void setPrice(String price) {
        this.Price = price;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        this.Status = status;
    }
}
