package com.storm.view.pharma;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class PharmaItem {
    private final StringProperty sno;
    private final StringProperty itemId;
    private final StringProperty itemName;
    private final StringProperty quantity;
    private final StringProperty price;

    public PharmaItem(String sno, String itemId, String itemName, String quantity, String price) {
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
}
