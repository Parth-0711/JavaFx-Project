package com.storm.view.pharma;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class MedicineItem {
    private final StringProperty sno;
    private final StringProperty name;
    private final StringProperty batch;
    private final StringProperty expiry;
    private final StringProperty quantity;
    private final StringProperty price;
    private final StringProperty status;

    public MedicineItem(String sno, String name, String batch, String expiry, String quantity, String price, String status) {
        this.sno = new SimpleStringProperty(sno);
        this.name = new SimpleStringProperty(name);
        this.batch = new SimpleStringProperty(batch);
        this.expiry = new SimpleStringProperty(expiry);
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

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public String getBatch() {
        return batch.get();
    }

    public StringProperty batchProperty() {
        return batch;
    }

    public String getExpiry() {
        return expiry.get();
    }

    public StringProperty expiryProperty() {
        return expiry;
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