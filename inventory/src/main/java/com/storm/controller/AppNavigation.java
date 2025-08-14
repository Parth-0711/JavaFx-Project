package com.storm.controller;

import javafx.scene.Node;
import javafx.scene.layout.StackPane;

import com.storm.view.Clothing.ClohingUserDashboard;
import com.storm.view.Electronic.UserDashboard;
import com.storm.view.Grocery.GroceryUserDashboard;
import com.storm.view.pharma.PharmaUserDashboard;

public class AppNavigation {

    private StackPane contentArea;

    public AppNavigation(StackPane contentArea) {
        this.contentArea = contentArea;
    }

    public void switchToClothing() {
        Node clothingView = new ClohingUserDashboard().getView();
        contentArea.getChildren().setAll(clothingView);
    }

    public void switchToElectronics() {
        Node electronicsView = new UserDashboard().getView();
        contentArea.getChildren().setAll(electronicsView);
    }

    public void switchToGrocery() {
        Node groceryView = new GroceryUserDashboard().getView();
        contentArea.getChildren().setAll(groceryView);
    }

    public void switchToPharmaceutical() {
        Node pharmaView = new PharmaUserDashboard().getView();
        contentArea.getChildren().setAll(pharmaView);
    }

    // Add more methods for Login, Signup, etc. if needed
    
}
