package com.mycompany.mavenproject4;

import com.mycompany.mavenproject4.controller.MainController;
import com.mycompany.mavenproject4.model.*;
import com.mycompany.mavenproject4.view.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // Model
        Member member = new MemberPremium("20260001", "Budi", 20, "081234567890",
                new Membership("Premium", 3, 350000), "Sauna, kelas yoga");
        Pelatih pelatih = new Pelatih("PT001", "Andi", "Kebugaran", 5);

        // View
        MainView view = new MainView();

        // Controller
        new MainController(member, pelatih, view);

        stage.setTitle("Sistem Manajemen Gym - MVC");
        stage.setScene(new Scene(view.getRoot(), 1000, 760));
        stage.setMinWidth(700);
        stage.setMinHeight(500);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
