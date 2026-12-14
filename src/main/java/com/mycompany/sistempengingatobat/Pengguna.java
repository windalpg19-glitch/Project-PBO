package com.mycompany.sistempengingatobat;

// [Praktikum 11 - Langkah 2] Import interface Serializable agar objek bisa diserialisasi
import java.io.Serializable;

// [Praktikum 11 - Langkah 2] Pengguna (setara Civitas) mengimplementasikan Serializable,
// sehingga seluruh turunannya (Pasien, PasienBaru, PasienKhusus, Dokter) ikut dapat diserialisasi
public abstract class Pengguna implements Serializable {
    // serialVersionUID = identitas versi class saat proses serialization/deserialization
    private static final long serialVersionUID = 1L;

    protected String nama;

    public Pengguna(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public abstract String getPeran();

    public void tampilkanIdentitas() {
        System.out.println("Nama : " + nama);
        System.out.println("Peran : " + getPeran());
    }
}
