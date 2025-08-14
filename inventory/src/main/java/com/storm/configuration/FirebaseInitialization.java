package com.storm.configuration;

import java.io.FileInputStream;
import java.io.IOException;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.storm.controller.FireStoreController;

public class FirebaseInitialization {

    public static void initializeFirebase() throws IOException {

        // Load the firebase.json from src/main/resources
        // InputStream serviceAccount =
        // FirebaseInitialization.class.getClassLoader().getResourceAsStream("inventory/src/main/resources/inventory-6bed6-firebase-adminsdk-fbsvc-5a95788caf.json");

        FileInputStream serviceAccount = new FileInputStream(
                "Invoice&InventoryManagement demo navigation/Invoice&InventoryManagement/Invoice&InventoryManagement/inventory/src/main/resources/inventory-6bed6-firebase-adminsdk-fbsvc-5a95788caf.json");

        // if (serviceAccount == null) {
        // throw new IOException("❌ 'firebase.json' not found in src/main/resources.");
        // }

        // Build Firebase options
        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        // Only initialize if not already initialized
        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseApp.initializeApp(options);
        }

        // Get Firestore instance
        Firestore db = FirestoreClient.getFirestore();

        FireStoreController.fireDB = db;
    }
}
