package com.mycompany.sistempengingatobat;

// [Praktikum 11 - Langkah 3] Import interface Serializable
import java.io.Serializable;

// [Praktikum 11 - Langkah 3] KartuObat (setara KartuTandaMahasiswa) adalah bagian dari Pasien
// (relasi composition), jadi harus Serializable agar ikut tersimpan saat Pasien diserialisasi
public class KartuObat implements Serializable {
    // Identitas versi class untuk proses serialization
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

