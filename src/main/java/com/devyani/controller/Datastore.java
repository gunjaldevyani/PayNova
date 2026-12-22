package com.devyani.controller;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Datastore extends Application {

    static final String PROJECT_ID = "myfxproject-7c789";
    static final String API_KEY = "AIzaSyAsDaXjxHYHD8CnQYpkcoXUFuwE9a6Yhak";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        TextField nameField = new TextField();
        nameField.setPromptText("name");

        TextField date = new TextField();
        date.setPromptText("date");

        TextField detailsField = new TextField();
        detailsField.setPromptText("client details");

        TextField due = new TextField();
        due.setPromptText("due amount");

        TextField invoice = new TextField();
        invoice.setPromptText("invoice amount");

        TextField statusField = new TextField();
        statusField.setPromptText("status");

        Button addButton = new Button("Add to Firestore");
        Button readButton = new Button("Read All Users");
        Button updateButton = new Button("Update User");
        Button deleteButton = new Button("Delete User");
        Label resultLabel = new Label();

        addButton.setOnAction(e -> {
            String name = nameField.getText();
            String datefield = date.getText();
            String result = addUserToFirestore(name, datefield);
            resultLabel.setText(result);

            
        });

        readButton.setOnAction(e -> {
            String result = readUsersFromFirestore();
            resultLabel.setText(result);
        });

        updateButton.setOnAction(e -> {
            String docId = nameField.getText(); // Assuming nameField holds doc ID
            String name = date.getText();
            String age = detailsField.getText();
            String result = updateUserInFirestore(docId, name, age);
            resultLabel.setText(result);
        });

        deleteButton.setOnAction(e -> {
            String docId = nameField.getText(); // Use as doc ID
            String result = deleteUserFromFirestore(docId);
            resultLabel.setText(result);
        });

        HBox buttonBox = new HBox(10, addButton, readButton, updateButton, deleteButton);
        VBox root = new VBox(10, nameField, date, due, invoice, detailsField, statusField, buttonBox, resultLabel);
        root.setPadding(new Insets(20));

        primaryStage.setScene(new Scene(root, 600, 400));
        primaryStage.setTitle("Firestore JavaFX Demo");
        primaryStage.show();
    }

    static String addUserToFirestore(String name, String age) {
        if (name.isEmpty() || age.isEmpty()) {
            return "Please enter both name and age.";
        }

        String endpoint = String.format(
                "https://firestore.googleapis.com/v1/projects/%s/databases/(default)/documents/users?key=%s",
                PROJECT_ID, API_KEY);

        String payload = String.format(
                "{\"fields\":{\"name\":{\"stringValue\":\"%s\"}, \"age\":{\"integerValue\":\"%s\"}}}",
                name, age);

        try {
            URL url = new URL(endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.getBytes(StandardCharsets.UTF_8));
            }

            InputStream is = conn.getInputStream();
            byte[] responseBytes = is.readAllBytes();
            String response = new String(responseBytes, StandardCharsets.UTF_8);
            is.close();
            conn.disconnect();
            return "Added! Firestore says:\n" + response;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    static String readUsersFromFirestore() {
        String endpoint = String.format(
                "https://firestore.googleapis.com/v1/projects/%s/databases/(default)/documents/users?key=%s",
                PROJECT_ID, API_KEY);

        try {
            URL url = new URL(endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-Type", "application/json");

            InputStream is = conn.getInputStream();
            byte[] responseBytes = is.readAllBytes();
            String response = new String(responseBytes, StandardCharsets.UTF_8);
            is.close();
            conn.disconnect();
            return "Users in Firestore:\n" + response;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    static String updateUserInFirestore(String docId, String name, String age) {
        if (docId.isEmpty() || name.isEmpty() || age.isEmpty()) {
            return "Enter doc ID, name, and age to update.";
        }

        String endpoint = String.format(
                "https://firestore.googleapis.com/v1/projects/%s/databases/(default)/documents/users/%s?key=%s",
                PROJECT_ID, docId, API_KEY);

        String payload = String.format(
                "{\"fields\":{\"name\":{\"stringValue\":\"%s\"}, \"age\":{\"integerValue\":\"%s\"}}}",
                name, age);

        try {
            URL url = new URL(endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("X-HTTP-Method-Override", "PATCH");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.getBytes(StandardCharsets.UTF_8));
            }

            InputStream is = conn.getInputStream();
            byte[] responseBytes = is.readAllBytes();
            String response = new String(responseBytes, StandardCharsets.UTF_8);
            is.close();
            conn.disconnect();
            return "Updated! Firestore says:\n" + response;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    static String deleteUserFromFirestore(String docId) {
        if (docId.isEmpty()) {
            return "Enter a document ID to delete.";
        }

        String endpoint = String.format(
                "https://firestore.googleapis.com/v1/projects/%s/databases/(default)/documents/users/%s?key=%s",
                PROJECT_ID, docId, API_KEY);

        try {
            URL url = new URL(endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("DELETE");
            conn.setRequestProperty("Content-Type", "application/json");

            int responseCode = conn.getResponseCode();
            conn.disconnect();
            if (responseCode == 200 || responseCode == 204) {
                return "Deleted successfully!";
            } else {
                return "Delete failed. HTTP code: " + responseCode;
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public static void storeCustomerData(userdata customer, String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'storeCustomerData'");
    }
}
