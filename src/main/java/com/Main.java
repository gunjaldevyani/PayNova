package com;

import com.configuration.FirebaseIntialization;
import com.devyani.Home.Titlepage;
import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        FirebaseIntialization.initialize();
        Application.launch(Titlepage.class,args);
    }
}
