package com.storm.view.pharma;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class BookInvoice {

    private final IntegerProperty serialNo;
    private final StringProperty NameofProduct;
    private final DoubleProperty amount;

    public BookInvoice(int serialNo, String NameofProduct, double amount) {
        this.serialNo = new SimpleIntegerProperty(serialNo);
        this.NameofProduct = new SimpleStringProperty(NameofProduct);
        this.amount = new SimpleDoubleProperty(amount);
    }

    public IntegerProperty serialNoProperty() { return serialNo; }
    public StringProperty bookIdProperty() { return NameofProduct; }
    public DoubleProperty amountProperty() { return amount; }
}

    
