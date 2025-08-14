// package com.storm.view.Electronic;

// import javafx.beans.property.SimpleStringProperty;
// import javafx.beans.property.StringProperty;

// public class ElecItem {
//     private final StringProperty sno;
//     private final StringProperty name;
//     private final StringProperty batch;
//     //private final StringProperty expiry;
//     private final StringProperty quantity;
//     private final StringProperty price;
//     private final StringProperty status;

//     public ElecItem(String sno, String name, String batch, String quantity, String price, String status) {
//         this.sno = new SimpleStringProperty(sno);
//         this.name = new SimpleStringProperty(name);
//         this.batch = new SimpleStringProperty(batch);
//        // this.expiry = new SimpleStringProperty(expiry);
//         this.quantity = new SimpleStringProperty(quantity);
//         this.price = new SimpleStringProperty(price);
//         this.status = new SimpleStringProperty(status);
//     }

//     public StringProperty snoProperty() { return sno; }
//     public StringProperty nameProperty() { return name; }
//     public StringProperty batchProperty() { return batch; }
//     //public StringProperty expiryProperty() { return expiry; }
//     public StringProperty quantityProperty() { return quantity; }
//     public StringProperty priceProperty() { return price; }
//     public StringProperty statusProperty() { return status; }
    

//     // Add these getters for filtering/searching
//     public String getName() {
//         return name.get();
//     }

//     public String getSno() {
//         return sno.get();
//     }

//     public String getBatch() {
//         return batch.get();
//     }

//     // public String getExpiry() {
//     //     return expiry.get();
//     // }

//     public String getQuantity() {
//         return quantity.get();
//     }

//     public String getPrice() {
//         return price.get();
//     }

//     public String getStatus() {
//         return status.get();
//     }

//     public String getItemE_Name() {
//         // TODO Auto-generated method stub
//         throw new UnsupportedOperationException("Unimplemented method 'getItemE_Name'");
//     }
// }




package com.storm.view.Electronic;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ElecItem {
    private final StringProperty sno;
    private final StringProperty itemId;
    private final StringProperty itemName;
    private final StringProperty quantity;
    private final StringProperty price;

    public ElecItem(String sno, String itemId, String itemName, String quantity, String price) {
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