package com.mycompany.sistempengingatobat.model;

// Sama seperti di Pengguna, dipakai buat serialization
import java.io.Serializable;

// KartuObat ini bagian dari Pasien (composition), jadi harus Serializable juga.
// Kalau tidak, Pasien gagal disimpan karena kartunya tidak ikut bisa disimpan
public class KartuObat implements Serializable {
    // Nomor versi class
    private static final long serialVersionUID = 1L;

    private String nomorKartu;

    public KartuObat(String nomorKartu) {
        this.nomorKartu = nomorKartu;
        System.out.println("Kartu obat dengan nomor " + nomorKartu + " dibuat.");
    }

    public String getNomorKartu() {
        return nomorKartu;
    }

    public void tampilkanKartu() {
        System.out.println("Kartu Pengingat Obat");
        System.out.println("Nomor: " + nomorKartu);
    }
}

