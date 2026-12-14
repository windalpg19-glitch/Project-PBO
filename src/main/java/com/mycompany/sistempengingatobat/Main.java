package com.mycompany.sistempengingatobat;

import com.mycompany.sistempengingatobat.model.*;
import com.mycompany.sistempengingatobat.view.MainView;
import com.mycompany.sistempengingatobat.controller.MainController;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Main cuma buat nyambungin model, view, dan controller
public class Main extends Application {

    private MainController controller;

    @Override
    public void start(Stage primaryStage) {

        // objek model
        Pasien pasien = new Pasien("Winda", "OBT001", "Demam");
        Dokter dokter = new Dokter("Dr. Andi", "Umum");

        JadwalMinum paracetamol = null;
        JadwalMinum vitamin = null;
        try {
            paracetamol = new JadwalMinum("Paracetamol", 8);
            vitamin = new JadwalMinum("Vitamin", 20);
            dokter.tambahJadwal(paracetamol);
            dokter.tambahJadwal(vitamin);
        } catch (WaktuMinumTidakValidException e) {
            System.out.println("Gagal membuat jadwal: " + e.getMessage());
        }

        // view dan controller
        MainView view = new MainView();

        controller = new MainController(pasien, dokter, paracetamol, vitamin, view);

        Scene scene = new Scene(view.getRoot(), 1000, 820);
        primaryStage.setTitle("Sistem Pengingat Obat - MVC");
        primaryStage.setMinWidth(850);
        primaryStage.setMinHeight(700);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
