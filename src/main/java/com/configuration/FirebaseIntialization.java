package com.configuration;
import java.io.FileInputStream;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.io.IOException;

public class FirebaseIntialization {
    public static Firestore db;

    public static void initialize() {
        try {
            FileInputStream serviceAccount = new FileInputStream(
                    "src\\main\\resources\\myfxproject-7c789-firebase-adminsdk-fbsvc-d975141a5c.json");

            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            FirebaseApp.initializeApp(options);
            db = FirestoreClient.getFirestore();
            System.out.println("Firebase Initialized Successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
