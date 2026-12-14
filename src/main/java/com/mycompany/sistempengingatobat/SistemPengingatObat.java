package com.mycompany.sistempengingatobat;

// [Praktikum 11 - Langkah 4] Import untuk File I/O, Stream, dan Serialization
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

// [Praktikum 10 - Langkah 3] Import Collection Framework
import java.util.ArrayList;
import java.util.HashMap;

public class SistemPengingatObat {
    public static void main(String[] args) {
        Pasien pasien = new Pasien("Winda", "OBT001", "Demam");
        pasien.tampilkanData();
        pasien.tampilkanKartuObat();
        pasien.lakukanPengingat();

        System.out.println();

        Dokter dokter = new Dokter("Dr. Andi", "Umum");
        JadwalMinum jadwalPagi;
        JadwalMinum jadwalMalam;

        try {
            jadwalPagi = new JadwalMinum("Paracetamol", 8);
            jadwalMalam = new JadwalMinum("Vitamin", 20);
            dokter.tambahJadwal(jadwalPagi);
            dokter.tambahJadwal(jadwalMalam);
            dokter.tampilkanDaftarJadwal();
            dokter.konsultasi(pasien);

            System.out.println();
            dokter.aturPengingat("Amoxicillin", 14, "Minum sesuai petunjuk dokter");
            dokter.aturPengingat("Obat salah", 25);
        } catch (WaktuMinumTidakValidException e) {
            System.out.println("Pengingat gagal dibuat: " + e.getMessage());
        } finally {
            System.out.println("Proses pengaturan pengingat selesai.");
        }

        System.out.println();

        PasienBaru pasienBaru = new PasienBaru("Salsa", "OBT002", "Batuk", "Rawat jalan", 3);
        pasienBaru.tampilkanIdentitas();
        pasienBaru.tampilkanPerawatan();

        System.out.println();

        PasienKhusus pasienKhusus = new PasienKhusus("Rani", "OBT003", "Alergi", "Obat resep", 2);
        pasienKhusus.tampilkanData();

        System.out.println();

        Pengguna[] daftarPengguna = {pasien, dokter, pasienBaru, pasienKhusus};
        for (Pengguna pengguna : daftarPengguna) {
            pengguna.tampilkanIdentitas();
            if (pengguna instanceof Pengingat) {
                ((Pengingat) pengguna).lakukanPengingat();
            }
            System.out.println();
        }

        // ====================================================================
        // PRAKTIKUM 10 - COLLECTION FRAMEWORK (ArrayList & HashMap)
        // ====================================================================

        // [Praktikum 10 - Langkah 4] Membuat ArrayList untuk menyimpan beberapa objek Pasien
        // (setara daftarMahasiswa). ArrayList berukuran dinamis dan mempertahankan urutan elemen.
        ArrayList<Pasien> daftarPasien = new ArrayList<>();

        // Membuat objek pasien tambahan
        Pasien pasien2 = new Pasien("Andi", "OBT004", "Flu");
        Pasien pasien3 = new Pasien("Budi", "OBT005", "Sakit kepala");

        // Menambahkan pasien ke ArrayList dengan add()
        // (variabel "pasien" sudah dibuat di awal main(), tidak perlu dibuat ulang)
        daftarPasien.add(pasien);
        daftarPasien.add(pasien2);
        daftarPasien.add(pasien3);

        // [Praktikum 10 - Langkah 5] Menampilkan seluruh data pasien dari ArrayList
        System.out.println("\n=== DAFTAR PASIEN ===");

        // for-each membaca setiap objek Pasien di dalam ArrayList
        for (Pasien p : daftarPasien) {
            p.tampilkanData();
            System.out.println("--------------------");
        }

        // size() menghasilkan jumlah elemen yang tersimpan
        System.out.println("Jumlah Pasien: " + daftarPasien.size());

        // [Praktikum 10 - Langkah 6] Membuat HashMap untuk menyimpan data berdasarkan nomor pasien
        // (setara nilaiMahasiswa). Key = nomor pasien (unik), Value = jumlah minum obat per hari.
        HashMap<String, Integer> jumlahMinumPasien = new HashMap<>();

        // put() memasukkan pasangan key-value
        jumlahMinumPasien.put(pasien.getNomorPasien(), 3);
        jumlahMinumPasien.put(pasien2.getNomorPasien(), 2);
        jumlahMinumPasien.put(pasien3.getNomorPasien(), 1);

        // [Praktikum 10 - Langkah 7] Menampilkan dan memperbarui nilai pada HashMap
        System.out.println("\n=== JUMLAH MINUM OBAT PASIEN ===");

        // get() mengambil value berdasarkan key
        System.out.println(
            "Jumlah minum " + pasien.getNama() + ": "
            + jumlahMinumPasien.get(pasien.getNomorPasien()) + " kali/hari"
        );

        // put() dengan key yang sama akan memperbarui value
        jumlahMinumPasien.put(pasien.getNomorPasien(), 4);

        // Menampilkan nilai setelah diperbarui
        System.out.println(
            "Jumlah minum setelah diperbarui: "
            + jumlahMinumPasien.get(pasien.getNomorPasien()) + " kali/hari"
        );

        // [Praktikum 10 - Langkah 8] Menghapus data dari ArrayList dan HashMap
        System.out.println("\n=== MENGHAPUS DATA ===");

        // remove() pada ArrayList menghapus objek pasien
        daftarPasien.remove(pasien3);

        // remove() pada HashMap menghapus pasangan key-value berdasarkan key
        jumlahMinumPasien.remove(pasien3.getNomorPasien());

        // Menampilkan jumlah data setelah dihapus
        System.out.println("Jumlah pasien sekarang: " + daftarPasien.size());
        System.out.println("Jumlah data minum obat sekarang: " + jumlahMinumPasien.size());

        // ====================================================================
        // PRAKTIKUM 11 - FILE I/O, STREAM, SERIALIZATION & DESERIALIZATION
        // ====================================================================

        // [Praktikum 11 - Langkah 5] Menyimpan data pasien ke file teks
        System.out.println("\n=== MENYIMPAN FILE TEKS ===");

        // try-with-resources: BufferedWriter (membungkus FileWriter) otomatis ditutup setelah selesai
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("data_pasien.txt"))) {

            // write() menulis teks, newLine() membuat baris baru
            writer.write("DATA PASIEN");
            writer.newLine();

            writer.write("Nama          : " + pasien.getNama());
            writer.newLine();

            writer.write("Nomor Pasien  : " + pasien.getNomorPasien());
            writer.newLine();

            writer.write("Keluhan       : " + pasien.getKeluhan());
            writer.newLine();

            System.out.println("Data berhasil disimpan ke file.");

        } catch (IOException e) {
            // IOException ditangani bila penulisan file gagal
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }

        // [Praktikum 11 - Langkah 7] Membaca data pasien dari file teks
        System.out.println("\n=== MEMBACA FILE TEKS ===");

        // BufferedReader (membungkus FileReader) membaca isi file secara bertahap
        try (BufferedReader reader =
                new BufferedReader(new FileReader("data_pasien.txt"))) {

            String baris;

            // readLine() mengambil satu baris; berhenti saat hasilnya null (akhir file)
            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        // [Praktikum 11 - Langkah 8] Serialization: menyimpan objek Pasien ke file biner
        System.out.println("\n=== SERIALIZATION ===");

        // FileOutputStream = aliran byte ke file, ObjectOutputStream = menulis objek Java
        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream("pasien.ser"))) {

            // writeObject() menyimpan objek (beserta KartuObat di dalamnya) ke pasien.ser
            output.writeObject(pasien);

            System.out.println("Objek pasien berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan objek: " + e.getMessage());
        }

        // [Praktikum 11 - Langkah 9] Deserialization: membaca kembali objek Pasien dari file
        System.out.println("\n=== DESERIALIZATION ===");

        // FileInputStream = aliran byte dari file, ObjectInputStream = mengembalikan data menjadi objek
        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream("pasien.ser"))) {

            // readObject() mengembalikan Object, sehingga perlu casting ke Pasien
            Pasien data = (Pasien) input.readObject();

            System.out.println("Objek pasien berhasil dibaca.");
            // Objek hasil deserialization dapat memakai method seperti objek biasa
            data.tampilkanData();
            data.tampilkanKartuObat();

        } catch (IOException | ClassNotFoundException e) {
            // ClassNotFoundException terjadi bila class objek tidak ditemukan saat dibaca
            System.out.println("Gagal membaca objek: " + e.getMessage());
        }
    }
}
