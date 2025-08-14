package com.storm;

import com.storm.configuration.FirebaseInitialization;
import com.storm.controller.FireStoreController;
import com.storm.view.Admin.AdminDashboard;
import com.storm.view.Admin.DashboardPage;
import com.storm.view.Auth.LandingPage;
import com.storm.view.Auth.LoginPage;
import com.storm.view.Auth.Page1;
import com.storm.view.Clothing.ClohingUserDashboard;
import com.storm.view.Electronic.UserDashboard;
import com.storm.view.Grocery.GroceryUserDashboard;
import com.storm.view.pharma.PharmaDashboard;
import com.storm.view.pharma.PharmaUserDashboard;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        try {
            FirebaseInitialization.initializeFirebase();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Application.launch(LandingPage.class, args);
    }
}