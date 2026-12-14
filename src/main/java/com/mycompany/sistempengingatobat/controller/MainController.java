package com.mycompany.sistempengingatobat.controller;

import com.mycompany.sistempengingatobat.model.*;
import com.mycompany.sistempengingatobat.view.MainView;

import javafx.scene.control.Alert;

public class MainController {

    private Pasien pasien;
    private final Dokter dokter;
    private final JadwalMinum jadwalParacetamol;
    private final JadwalMinum jadwalVitamin;
    private final MainView view;

    public MainController(Pasien pasien, Dokter dokter,
            JadwalMinum jadwalParacetamol, JadwalMinum jadwalVitamin, MainView view) {
        this.pasien = pasien;
        this.dokter = dokter;
        this.jadwalParacetamol = jadwalParacetamol;
        this.jadwalVitamin = jadwalVitamin;
        this.view = view;

        aturEvent();
        perbaruiInformasi();
        view.isiForm(pasien.getNama(), pasien.getNomorPasien(), pasien.getKeluhan());
    }

    // pasang event ke tombol
    private void aturEvent() {
        view.getBtnSimpan().setOnAction(event -> simpanData());
        view.getBtnReset().setOnAction(event -> resetForm());
        view.getBtnData().setOnAction(event -> tampilkanData());
        view.getBtnKartu().setOnAction(event -> tampilkanKartu());
        view.getBtnJadwalObat().setOnAction(event -> tampilkanJadwalObat());
        view.getBtnKonsultasi().setOnAction(event -> tampilkanKonsultasi());
        view.getBtnKegiatan().setOnAction(event -> tampilkanKegiatan());
        view.getBtnJadwalDokter().setOnAction(event -> tampilkanJadwalDokter());
        view.getBtnAtur().setOnAction(event -> aturPengingat());
        view.getBtnBersihkan().setOnAction(event -> view.clearOutput());
        view.getJamField().setOnAction(event -> aturPengingat());
    }

    private void perbaruiInformasi() {
        view.tampilkanInformasi(
                pasien.getNama(),
                pasien.getNomorPasien(),
                pasien.getKeluhan(),
                pasien.getPeran());
    }

    private void simpanData() {
        String nama = view.getNamaInput().trim();
        String nomor = view.getNomorInput().trim();
        String keluhan = view.getKeluhanInput();

        if (nama.isEmpty() || nomor.isEmpty() || keluhan == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Validasi Form", "Semua kolom wajib diisi.");
            view.setStatus("Gagal: masih ada kolom kosong.");
            return;
        }

        if (!nomor.matches("[A-Za-z0-9]{4,15}")) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Nomor Pasien Tidak Valid",
                    "Nomor pasien harus 4 sampai 15 karakter (huruf/angka).");
            view.setStatus("Gagal: format nomor pasien tidak valid.");
            return;
        }

        if (nama.length() < 3) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Nama Tidak Valid", "Nama minimal 3 karakter.");
            view.setStatus("Gagal: nama terlalu pendek.");
            return;
        }

        pasien = new Pasien(nama, nomor, keluhan);

        perbaruiInformasi();
        view.isiForm(nama, nomor, keluhan);
        view.setStatus("Data pasien berhasil disimpan.");
        view.appendOutput("Data pasien " + nama + " berhasil disimpan.\n\n");
        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Data pasien telah diperbarui.");
    }

    private void resetForm() {
        view.isiForm(pasien.getNama(), pasien.getNomorPasien(), pasien.getKeluhan());
        view.setStatus("Form dikembalikan ke data tersimpan.");
    }

    private void tampilkanData() {
        pasien.tampilkanData();

        view.appendOutput("=== DATA PASIEN ===\n");
        view.appendOutput("Nama    : " + pasien.getNama() + "\n");
        view.appendOutput("No.     : " + pasien.getNomorPasien() + "\n");
        view.appendOutput("Keluhan : " + pasien.getKeluhan() + "\n");
        view.appendOutput("Peran   : " + pasien.getPeran() + "\n\n");
    }

    private void tampilkanKartu() {
        pasien.tampilkanKartuObat();

        view.appendOutput("=== KARTU OBAT ===\n");
        view.appendOutput("Nomor Kartu: " + pasien.getNomorPasien() + "\n\n");
    }

    private void tampilkanJadwalObat() {
        dokter.tampilkanDaftarJadwal();

        view.appendOutput("=== DAFTAR JADWAL OBAT ===\n");
        // ambil semua jadwal dari dokter, jadi jadwal baru ikut tampil
        for (JadwalMinum j : dokter.getDaftarJadwal()) {
            view.appendOutput(j.getNamaObat() + " (jam " + j.getJam() + ".00)\n");
        }
        view.appendOutput("\n");
    }

    private void tampilkanKonsultasi() {
        dokter.konsultasi(pasien);

        view.appendOutput(dokter.getNama() + " membantu mengatur jadwal obat untuk "
                + pasien.getNama() + ".\n\n");
    }

    private void tampilkanKegiatan() {
        pasien.lakukanPengingat();

        view.appendOutput("Pengingat obat aktif untuk " + pasien.getNama() + ".\n\n");
    }

    private void tampilkanJadwalDokter() {
        dokter.tampilkanJadwal();

        view.appendOutput("Jadwal dokter berhasil ditampilkan.\n");
        view.appendOutput("Detail jadwal dapat dilihat pada Output NetBeans.\n\n");
    }

    private void aturPengingat() {
        String namaObat = view.getObatInput().trim();

        if (namaObat.isEmpty()) {
            view.appendOutput("Nama obat harus diisi.\n\n");
            view.tampilkanAlert(Alert.AlertType.WARNING, "Validasi Form", "Nama obat harus diisi.");
            return;
        }

        try {
            int jam = Integer.parseInt(view.getJamInput().trim());

            dokter.aturPengingat(namaObat, jam);

            view.appendOutput(dokter.getNama() + " berhasil mengatur pengingat "
                    + namaObat + " jam " + jam + ".00 untuk " + pasien.getNama() + ".\n\n");
            view.clearJadwalInput();

        } catch (NumberFormatException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Jam Tidak Valid",
                    "Jam harus berupa bilangan bulat.");
            view.appendOutput("Input jam harus berupa angka.\n\n");

        } catch (WaktuMinumTidakValidException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Jam Tidak Valid", e.getMessage());
            view.appendOutput("Gagal mengatur pengingat: " + e.getMessage() + "\n\n");
        }
    }
}
