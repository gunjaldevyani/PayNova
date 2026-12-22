package com.configuration;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import javafx.application.Application;
import javafx.stage.Stage;

public class FirebaseController extends Application {
    private static final String API_KEY = "AIzaSyAsDaXjxHYHD8CnQYpkcoXUFuwE9a6Yhak";
    private static final String PROJECT_ID = "myfxproject-7c789";
    //private static final String document = LoginView.mailId;

    // For Register
    public boolean createUserWithAuth(String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String payLoad = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email,
                    password);

            OutputStream os = null;

            os = conn.getOutputStream();
            os.write(payLoad.getBytes());

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    // For Login
    public boolean loginUserWithAuth(String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String payLoad = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email,
                    password);

            OutputStream os = null;

            os = conn.getOutputStream();
            os.write(payLoad.getBytes());

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }


     public void addUserToFirebase(String collectionName, String docId, Map map) {

        FirebaseIntialization.db.collection(collectionName).document(docId).set(map);
        System.out.println("data added to firestore");
        System.out.println("========================="+FirebaseIntialization.db+"++++++++++++++");

    }

    // get all data
    public List<QueryDocumentSnapshot> getAllDocuments(String collectionName) throws Exception {
        List<QueryDocumentSnapshot> documents = FirebaseIntialization.db.collection(collectionName).get().get().getDocuments();
        System.out.println(documents);
        return documents;

    }

    @Override
    public void start(Stage arg0) throws Exception {

    }
}
