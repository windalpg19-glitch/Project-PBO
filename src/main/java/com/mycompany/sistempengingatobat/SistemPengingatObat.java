package com.mycompany.sistempengingatobat;

// Import buat baca/tulis file dan serialization
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

// Import buat ArrayList dan HashMap
import java.util.ArrayList;
import java.util.HashMap;

import com.mycompany.sistempengingatobat.model.*;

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

        // ===== Bagian Collection (ArrayList & HashMap) =====

        // ArrayList buat nampung banyak pasien. Ukurannya bisa nambah/kurang sendiri
        ArrayList<Pasien> daftarPasien = new ArrayList<>();

        // Bikin dua pasien tambahan
        Pasien pasien2 = new Pasien("Andi", "OBT004", "Flu");
        Pasien pasien3 = new Pasien("Budi", "OBT005", "Sakit kepala");

        // Masukkan ke list pakai add(). Pasien "Winda" sudah dibuat di atas, jadi tinggal dipakai
        daftarPasien.add(pasien);
        daftarPasien.add(pasien2);
        daftarPasien.add(pasien3);

        // Tampilkan semua pasien di list
        System.out.println("\n=== DAFTAR PASIEN ===");

        // for-each: ambil satu-satu pasien dari list
        for (Pasien p : daftarPasien) {
            p.tampilkanData();
            System.out.println("--------------------");
        }

        // size() = jumlah isi list
        System.out.println("Jumlah Pasien: " + daftarPasien.size());

        // HashMap: key = nomor pasien (tidak boleh kembar), value = berapa kali minum obat per hari
        HashMap<String, Integer> jumlahMinumPasien = new HashMap<>();

        // put() = masukkan pasangan key-value
        jumlahMinumPasien.put(pasien.getNomorPasien(), 3);
        jumlahMinumPasien.put(pasien2.getNomorPasien(), 2);
        jumlahMinumPasien.put(pasien3.getNomorPasien(), 1);

        // Ambil dan ubah data
        System.out.println("\n=== JUMLAH MINUM OBAT PASIEN ===");

        // get() = ambil value lewat key-nya
        System.out.println(
            "Jumlah minum " + pasien.getNama() + ": "
            + jumlahMinumPasien.get(pasien.getNomorPasien()) + " kali/hari"
        );

        // put() dengan key yang sama = value lama ditimpa (update)
        jumlahMinumPasien.put(pasien.getNomorPasien(), 4);

        // Cek hasil updatenya
        System.out.println(
            "Jumlah minum setelah diperbarui: "
            + jumlahMinumPasien.get(pasien.getNomorPasien()) + " kali/hari"
        );

        // Hapus data
        System.out.println("\n=== MENGHAPUS DATA ===");

        // remove() di list: hapus objek pasiennya
        daftarPasien.remove(pasien3);

        // remove() di HashMap: hapus berdasarkan key
        jumlahMinumPasien.remove(pasien3.getNomorPasien());

        // Cek jumlahnya sekarang
        System.out.println("Jumlah pasien sekarang: " + daftarPasien.size());
        System.out.println("Jumlah data minum obat sekarang: " + jumlahMinumPasien.size());

        // ===== Bagian File I/O & Serialization =====

        // Simpan data pasien ke file teks
        System.out.println("\n=== MENYIMPAN FILE TEKS ===");

        // try-with-resources: writer otomatis ditutup setelah selesai, jadi tidak perlu close() manual
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("data_pasien.txt"))) {

            // write() buat nulis teks, newLine() buat pindah baris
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
            // Masuk sini kalau file gagal ditulis
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }

        // Baca lagi file yang tadi dibuat
        System.out.println("\n=== MEMBACA FILE TEKS ===");

        // BufferedReader baca file baris per baris
        try (BufferedReader reader =
                new BufferedReader(new FileReader("data_pasien.txt"))) {

            String baris;

            // readLine() ambil satu baris, kalau null berarti file sudah habis
            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        // Serialization: simpan seluruh objek Pasien ke file (format biner)
        System.out.println("\n=== SERIALIZATION ===");

        // FileOutputStream buat nulis byte ke file, ObjectOutputStream buat ngubah objek jadi byte
        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream("pasien.ser"))) {

            // writeObject() nyimpen objek pasien (termasuk KartuObat-nya) ke pasien.ser
            output.writeObject(pasien);

            System.out.println("Objek pasien berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan objek: " + e.getMessage());
        }

        // Deserialization: baca file tadi dan jadikan objek Pasien lagi
        System.out.println("\n=== DESERIALIZATION ===");

        // FileInputStream buat baca byte dari file, ObjectInputStream buat ngubahnya balik jadi objek
        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream("pasien.ser"))) {

            // readObject() hasilnya tipe Object, jadi di-casting dulu ke Pasien
            Pasien data = (Pasien) input.readObject();

            System.out.println("Objek pasien berhasil dibaca.");
            // Sekarang bisa dipakai kayak objek biasa
            data.tampilkanData();
            data.tampilkanKartuObat();

        } catch (IOException | ClassNotFoundException e) {
            // ClassNotFoundException muncul kalau class-nya tidak ketemu waktu dibaca
            System.out.println("Gagal membaca objek: " + e.getMessage());
        }
    }
}
