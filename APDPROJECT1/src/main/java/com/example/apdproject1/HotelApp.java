/**********************************************
 Project
 Course:APD 545 - Semester 5
 Last Name: Jain
 First Name: Jayneel
 ID: 101683237
 Section: NAA
 This assignment represents my own work in accordance with Seneca Academic Policy.
 Signature
 Date:07/08/25
 **********************************************/
package com.example.apdproject1;

import com.example.apdproject1.utils.SceneManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HotelApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // ✅ Set stage for global switching
        SceneManager.setStage(stage);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/apdproject1/views/welcome.fxml"));
        Scene scene = new Scene(loader.load(), 800, 600);
        stage.setTitle("Hotel ABC - Self-Service Kiosk");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
