package com.storm.view.Clothing;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ClothingItem {
    private final StringProperty sno;
    private final StringProperty itemId;
    private final StringProperty itemName;
    private final StringProperty quantity;
    private final StringProperty price;

    public ClothingItem(String sno, String itemId, String itemName, String quantity, String price) {
        this.sno = new SimpleStringProperty(sno);
        this.itemId = new SimpleStringProperty(itemId);
        this.itemName = new SimpleStringProperty(itemName);
        this.quantity = new SimpleStringProperty(quantity);
        this.price = new SimpleStringProperty(price);
    }

    public String getSno() {
        return sno.get();
    }

    public StringProperty snoProperty() {
        return sno;
    }

    public String getItemId() {
        return itemId.get();
    }

    public StringProperty itemIdProperty() {
        return itemId;
    }

    public String getItemName() {
        return itemName.get();
    }

    public StringProperty itemNameProperty() {
        return itemName;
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

    public String getBatch() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getBatch'");
    }

   
}










// package com.storm.view.Clothing;

// import javafx.beans.property.SimpleStringProperty;
// import javafx.beans.property.StringProperty;

// public class ClothingItem {
//     private final StringProperty sno;
//     private final StringProperty itemId;
//     private final StringProperty itemName;
//     private final StringProperty quantity;
//     private final StringProperty price;
//     private final StringProperty status;

//     public ClothingItem(String sno, String itemId, String itemName, String quantity, String price, String status) {
//         this.sno = new SimpleStringProperty(sno);
//         this.itemId = new SimpleStringProperty(itemId);
//         this.itemName = new SimpleStringProperty(itemName);
//         this.quantity = new SimpleStringProperty(quantity);
//         this.price = new SimpleStringProperty(price);
//         this.status = new SimpleStringProperty(status);
//     }

//     public String getSno() { return sno.get(); }
//     public StringProperty snoProperty() { return sno; }

//     public String getItemId() { return itemId.get(); }
//     public StringProperty itemIdProperty() { return itemId; }

//     public String getItemName() { return itemName.get(); }
//     public StringProperty itemNameProperty() { return itemName; }

//     public String getQuantity() { return quantity.get(); }
//     public StringProperty quantityProperty() { return quantity; }

//     public String getPrice() { return price.get(); }
//     public StringProperty priceProperty() { return price; }

//     public String getStatus() { return status.get(); }
//     public StringProperty statusProperty() { return status; }
// }
