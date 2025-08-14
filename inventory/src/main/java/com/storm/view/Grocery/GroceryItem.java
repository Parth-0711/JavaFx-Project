// package com.storm.view.Grocery;

// import javafx.beans.property.SimpleStringProperty;
// import javafx.beans.property.StringProperty;

// public class GroceryItem {
//     private final StringProperty sno;
//     private final StringProperty itemId;
//     private final StringProperty itemName;
//     private final StringProperty quantity;
//     private final StringProperty price;

//     public GroceryItem(String sno, String itemId, String itemName, String quantity, String price) {
//         this.sno = new SimpleStringProperty(sno);
//         this.itemId = new SimpleStringProperty(itemId);
//         this.itemName = new SimpleStringProperty(itemName);
//         this.quantity = new SimpleStringProperty(quantity);
//         this.price = new SimpleStringProperty(price);
//     }

//     public String getSno() {
//         return sno.get();
//     }

//     public StringProperty snoProperty() {
//         return sno;
//     }

//     public String getItemId() {
//         return itemId.get();
//     }

//     public StringProperty itemIdProperty() {
//         return itemId;
//     }

//     public String getItemName() {
//         return itemName.get();
//     }

//     public StringProperty itemNameProperty() {
//         return itemName;
//     }

//     public String getQuantity() {
//         return quantity.get();
//     }

//     public StringProperty quantityProperty() {
//         return quantity;
//     }

//     public String getPrice() {
//         return price.get();
//     }

//     public StringProperty priceProperty() {
//         return price;
//     }

//     public String getBatch() {
//         // TODO Auto-generated method stub
//         throw new UnsupportedOperationException("Unimplemented method 'getBatch'");
//     }

//     public String getStatus() {
//         // TODO Auto-generated method stub
//         throw new UnsupportedOperationException("Unimplemented method 'getStatus'");
//     }

//     public String getExpiry() {
//         // TODO Auto-generated method stub
//         throw new UnsupportedOperationException("Unimplemented method 'getExpiry'");
//     }
// }





package com.storm.view.Grocery;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class GroceryItem {
    private final StringProperty sno;
    private final StringProperty itemName;
    private final StringProperty batchId;
    private final StringProperty expiryDate;
    private final StringProperty quantity;
    private final StringProperty price;
    private final StringProperty status;

    public GroceryItem(String sno, String itemName, String batchId, String expiryDate, String quantity, String price, String status) {
        this.sno = new SimpleStringProperty(sno);
        this.itemName = new SimpleStringProperty(itemName);
        this.batchId = new SimpleStringProperty(batchId);
        this.expiryDate = new SimpleStringProperty(expiryDate);
        this.quantity = new SimpleStringProperty(quantity);
        this.price = new SimpleStringProperty(price);
        this.status = new SimpleStringProperty(status);
    }

    public String getSno() {
        return sno.get();
    }

    public StringProperty snoProperty() {
        return sno;
    }

    public String getItemName() {
        return itemName.get();
    }

    public StringProperty itemNameProperty() {
        return itemName;
    }

    public String getBatchId() {
        return batchId.get();
    }

    public StringProperty batchIdProperty() {
        return batchId;
    }

    public String getExpiryDate() {
        return expiryDate.get();
    }

    public StringProperty expiryDateProperty() {
        return expiryDate;
    }

    public String getQuantity() {
        return quantity.get();
    }

    public StringProperty quantityProperty() {
        return quantity;
    }

    public String getPrice() {
        return price.get();
    }

    public StringProperty priceProperty() {
        return price;
    }

    public String getStatus() {
        return status.get();
    }

    public StringProperty statusProperty() {
        return status;
    }
}
