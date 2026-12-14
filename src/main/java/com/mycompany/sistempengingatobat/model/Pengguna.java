package com.mycompany.sistempengingatobat.model;

// Biar objeknya bisa disimpan ke file (serialization)
import java.io.Serializable;

// Cukup di sini saja kasih Serializable, nanti Pasien, PasienBaru,
// PasienKhusus, dan Dokter otomatis ikut bisa disimpan
public abstract class Pengguna implements Serializable {
    // Semacam nomor versi class, dipakai Java waktu menyimpan dan membaca objek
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
