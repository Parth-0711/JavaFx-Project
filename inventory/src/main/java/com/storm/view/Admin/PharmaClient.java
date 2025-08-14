package com.storm.view.Admin;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class PharmaClient {
    private final StringProperty name;
    private final StringProperty email;
    private final StringProperty status;

    public PharmaClient(String name, String email, String status) {
        this.name = new SimpleStringProperty(name);
        this.email = new SimpleStringProperty(email);
        this.status = new SimpleStringProperty(status);
    }

    public StringProperty nameProperty() { return name; }
    public StringProperty emailProperty() { return email; }
    public StringProperty statusProperty() { return status; }

    public String getName() { return name.get(); }
    public String getEmail() { return email.get(); }
    public String getStatus() { return status.get(); }

    public void setStatus(String newStatus) {
        this.status.set(newStatus);
    }
}

