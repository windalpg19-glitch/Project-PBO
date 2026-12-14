package com.mycompany.sistempengingatobat.model;

public interface Pengingat {
    void lakukanPengingat();

    default void tampilkanJadwal() {
        System.out.println("Jadwal minum obat belum ditentukan.");
    }
}
