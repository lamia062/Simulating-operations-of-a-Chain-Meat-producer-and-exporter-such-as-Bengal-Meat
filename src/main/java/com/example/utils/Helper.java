package com.example.utils;

import javafx.scene.control.Alert;

public class Helper {
    public static void showAlert(String s){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Error");
        a.setHeaderText(null);
        a.setContentText(s);
        a.showAndWait();

    }


    public static void showAlert(String title,String message){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
