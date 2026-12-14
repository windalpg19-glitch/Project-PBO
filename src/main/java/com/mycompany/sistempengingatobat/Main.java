package com.mycompany.sistempengingatobat;

// [Pertemuan 12] Import library JavaFX
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// [Pertemuan 14] Import tambahan: ComboBox (pilihan keluhan) dan Alert (dialog notifikasi)
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;

/*
 * [Pertemuan 12 & 14] Main versi JavaFX (GUI).
 * Pertemuan 14 = form input, validasi, Alert, dan update tampilan secara langsung.
 * Class lain (Pasien, Dokter, JadwalMinum, dll) tidak diubah, tinggal dipakai.
 * Versi console Pertemuan 10-11 tetap ada di SistemPengingatObat.java.
 *
 * Padanan dengan modul:
 *   Mahasiswa -> Pasien, Dosen -> Dokter, MataKuliah -> JadwalMinum,
 *   NilaiTidakValidException -> WaktuMinumTidakValidException
 */
// [Pertemuan 12] Class utama JavaFX harus mewarisi Application
public class Main extends Application {

    // [Pertemuan 12] Atribut objek yang dipakai GUI
    // (setara mahasiswa, dosen, pbo, basisData, outputArea di modul)
    private Pasien pasien;
    private Dokter dokter;
    private JadwalMinum jadwalParacetamol;
    private JadwalMinum jadwalVitamin;
    private TextArea outputArea;

    // [Pertemuan 14] Label informasi dibuat jadi atribut supaya isinya bisa diperbarui
    // lewat perbaruiInformasi() (setara namaInfo, npmInfo, jurusanInfo, umurInfo, peranInfo)
    private Label namaInfo;
    private Label nomorInfo;
    private Label keluhanInfo;
    private Label peranInfo;

    // [Pertemuan 14] Komponen form input (setara namaField, npmField, jurusanBox, umurField)
    private TextField namaField;
    private TextField nomorField;
    private ComboBox<String> keluhanBox;

    // [Pertemuan 14] Kolom input jadwal (setara nilaiField) dijadikan atribut
    // supaya bisa dikosongkan setelah berhasil dan dipakai di event Enter
    private TextField obatField;
    private TextField jamField;

    // [Pertemuan 12] start() = tempat membangun tampilan. Stage = jendela utama aplikasi
    @Override
    public void start(Stage primaryStage) {

        // Bikin objek PBO pakai constructor yang sudah ada dari pertemuan sebelumnya
        pasien = new Pasien("Winda", "OBT001", "Demam");
        dokter = new Dokter("Dr. Andi", "Umum");

        // Constructor JadwalMinum bisa melempar exception (jam harus 0-23), jadi pakai try-catch
        try {
            jadwalParacetamol = new JadwalMinum("Paracetamol", 8);
            jadwalVitamin = new JadwalMinum("Vitamin", 20);

            // Dokter menyimpan jadwal-jadwal ini (association/aggregation, setara tambahMataKuliah)
            dokter.tambahJadwal(jadwalParacetamol);
            dokter.tambahJadwal(jadwalVitamin);
        } catch (WaktuMinumTidakValidException e) {
            System.out.println("Gagal membuat jadwal: " + e.getMessage());
        }

        // [Pertemuan 12] Label judul dan subjudul
        Label title = new Label("SISTEM PENGINGAT OBAT");
        Label subtitle = new Label("Data Pasien dan Aktivitas Pengingat");

        // [Pertemuan 12] GridPane: menyusun informasi pasien dalam baris dan kolom
        GridPane dataGrid = new GridPane();
        dataGrid.setHgap(12);
        dataGrid.setVgap(8);

        // [Pertemuan 14] Label dibuat kosong dulu, isinya diisi oleh perbaruiInformasi()
        namaInfo = new Label();
        nomorInfo = new Label();
        keluhanInfo = new Label();
        peranInfo = new Label();

        // addRow(nomorBaris, kolom1, kolom2, ...)
        dataGrid.addRow(0, new Label("Nama:"), namaInfo);
        dataGrid.addRow(1, new Label("No. Pasien:"), nomorInfo);
        dataGrid.addRow(2, new Label("Keluhan:"), keluhanInfo);
        dataGrid.addRow(3, new Label("Peran:"), peranInfo);

        // [Pertemuan 14] Panggil sekali di awal supaya info langsung tampil saat aplikasi dibuka
        perbaruiInformasi();

        // ===== [Pertemuan 14] Form input data pasien =====
        // TextField diisi data pasien saat ini, jadi user tinggal mengubah
        namaField = new TextField(pasien.getNama());
        nomorField = new TextField(pasien.nomorPasien);
        // setPromptText = teks petunjuk yang muncul kalau kolom kosong
        namaField.setPromptText("Masukkan nama pasien");
        nomorField.setPromptText("Contoh: OBT001");

        // ComboBox = pilihan tetap, jadi user tidak perlu mengetik keluhan sendiri
        keluhanBox = new ComboBox<>();
        keluhanBox.getItems().addAll("Demam", "Batuk", "Flu", "Alergi", "Sakit kepala");
        keluhanBox.setValue(pasien.keluhan);
        keluhanBox.setMaxWidth(Double.MAX_VALUE);

        // GridPane lagi, biar label dan kolom input sejajar rapi
        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(8);
        formGrid.addRow(0, new Label("Nama:"), namaField);
        formGrid.addRow(1, new Label("No. Pasien:"), nomorField);
        formGrid.addRow(2, new Label("Keluhan:"), keluhanBox);

        Button btnSimpan = new Button("Simpan Data");
        Button btnReset = new Button("Reset Form");
        HBox formButtons = new HBox(10, btnSimpan, btnReset);

        // Label status: memberi tahu hasil simpan/reset
        Label statusLabel = new Label("Lengkapi form, lalu tekan Simpan Data.");

        // [Pertemuan 12] Controls: Button buat menjalankan method dari class PBO
        Button btnData = new Button("Tampilkan Data");
        Button btnKartu = new Button("Tampilkan Kartu Obat");
        Button btnJadwalObat = new Button("Daftar Jadwal Obat");
        Button btnKonsultasi = new Button("Dokter Konsultasi");
        Button btnKegiatan = new Button("Kegiatan Pasien");
        Button btnJadwalDokter = new Button("Jadwal Dokter");

        // [Pertemuan 12] TextArea: tempat menampilkan hasil klik tombol
        outputArea = new TextArea();
        outputArea.setEditable(false); // user tidak boleh ngetik di sini
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(8);

        // [Pertemuan 12] TextField input (setara input nilai): di sini dipakai buat input jam minum obat
        // [Pertemuan 14] Tidak lagi variabel lokal, sekarang memakai atribut class
        obatField = new TextField();
        obatField.setPromptText("Nama obat");
        obatField.setPrefWidth(150);

        jamField = new TextField();
        jamField.setPromptText("Jam minum 0 - 23");
        jamField.setPrefWidth(170);

        Button btnJam = new Button("Atur Pengingat");

        // [Pertemuan 14] Tombol untuk menghapus isi output (data pasien tidak berubah)
        Button btnBersihkan = new Button("Bersihkan Output");

        // [Pertemuan 12] Event handling: setOnAction() menghubungkan tombol ke method
        btnData.setOnAction(event -> tampilkanData());
        btnKartu.setOnAction(event -> tampilkanKartu());
        btnJadwalObat.setOnAction(event -> tampilkanJadwalObat());
        btnKonsultasi.setOnAction(event -> tampilkanKonsultasi());
        btnKegiatan.setOnAction(event -> tampilkanKegiatan());
        btnJadwalDokter.setOnAction(event -> tampilkanJadwalDokter());
        // Tombol ini ambil isi TextField lalu dikirim ke method aturPengingat()
        btnJam.setOnAction(event -> aturPengingat(obatField.getText(), jamField.getText()));

        // [Pertemuan 14] Event handling untuk tombol baru
        btnSimpan.setOnAction(event -> simpanData(statusLabel));
        btnReset.setOnAction(event -> resetForm(statusLabel));
        btnBersihkan.setOnAction(event -> outputArea.clear());

        // [Pertemuan 14] Event handling di TextField: tekan Enter = sama seperti klik Atur Pengingat
        jamField.setOnAction(event -> aturPengingat(obatField.getText(), jamField.getText()));

        // [Pertemuan 12] Layout: HBox = susunan horizontal
        HBox buttonRow = new HBox(8, btnData, btnKartu, btnJadwalObat);
        HBox activityRow = new HBox(8, btnKonsultasi, btnKegiatan, btnJadwalDokter);
        HBox jamRow = new HBox(8, new Label("Jadwal baru:"), obatField, jamField, btnJam);

        // VBox = susunan vertikal (angka 12 = jarak antar komponen)
        // [Pertemuan 14] Form ditaruh setelah informasi pasien dan sebelum bagian aksi
        VBox content = new VBox(
                11,
                new Label("INFORMASI PASIEN"),
                dataGrid,

                new Label("FORM INPUT PASIEN"),
                formGrid,
                formButtons,
                statusLabel,

                new Label("AKSI PENGINGAT"),
                buttonRow,
                activityRow,
                jamRow,

                new Label("OUTPUT PROGRAM"),
                outputArea,
                btnBersihkan
        );
        content.setPadding(new Insets(20));

        // BorderPane = layout utama (Top, Center, dst)
        BorderPane root = new BorderPane();

        VBox header = new VBox(5, title, subtitle);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(18));

        root.setTop(header);       // header di atas
        // [Pertemuan 14] ScrollPane supaya semua komponen tetap bisa dilihat walau jendela kecil
        javafx.scene.control.ScrollPane scrollPane = new javafx.scene.control.ScrollPane(content);
        scrollPane.setFitToWidth(true);
        root.setCenter(scrollPane); // isi utama di tengah

        // [Pertemuan 12] Scene = wadah tampilan, lalu dipasang ke Stage
        // [Pertemuan 14] Ukuran dibesarkan jadi 850 x 740 karena komponennya bertambah
        Scene scene = new Scene(root, 850, 740);

        primaryStage.setTitle("Praktikum 12 & 14 - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ===================================================================
    // [Pertemuan 14] Update semua Label info sesuai objek pasien yang terbaru
    // ===================================================================
    private void perbaruiInformasi() {
        namaInfo.setText(pasien.getNama());
        nomorInfo.setText(pasien.nomorPasien);
        keluhanInfo.setText(pasien.keluhan);
        peranInfo.setText(pasien.getPeran());
    }

    // ===================================================================
    // [Pertemuan 14] Baca form, validasi, lalu simpan ke objek Pasien
    // ===================================================================
    private void simpanData(Label statusLabel) {
        // getText() / getValue() = ambil isi komponen, trim() = buang spasi di awal & akhir
        String nama = namaField.getText().trim();
        String nomor = nomorField.getText().trim();
        String keluhan = keluhanBox.getValue();

        // Validasi 1: semua kolom wajib diisi
        if (nama.isEmpty() || nomor.isEmpty() || keluhan == null) {
            tampilkanPeringatan("Validasi Form", "Semua kolom wajib diisi.");
            statusLabel.setText("Gagal: masih ada kolom kosong.");
            return; // berhenti, data lama tidak diubah
        }

        // Validasi 2: nomor pasien 4-15 karakter huruf/angka (contoh: OBT001)
        // matches() mengecek apakah teks cocok dengan pola (regex)
        if (!nomor.matches("[A-Za-z0-9]{4,15}")) {
            tampilkanPeringatan("Nomor Pasien Tidak Valid",
                    "Nomor pasien harus 4 sampai 15 karakter (huruf/angka).");
            statusLabel.setText("Gagal: format nomor pasien tidak valid.");
            return;
        }

        // Validasi 3: panjang nama minimal 3 karakter
        if (nama.length() < 3) {
            tampilkanPeringatan("Nama Tidak Valid", "Nama minimal 3 karakter.");
            statusLabel.setText("Gagal: nama terlalu pendek.");
            return;
        }

        // Semua valid -> bikin objek Pasien baru (otomatis bikin KartuObat baru juga)
        pasien = new Pasien(nama, nomor, keluhan);

        // Tampilan info langsung ikut berubah
        perbaruiInformasi();

        statusLabel.setText("Data pasien berhasil disimpan.");
        outputArea.appendText("Data pasien diperbarui: " + nama + " (" + nomor + ")\n\n");

        // Notifikasi berhasil pakai Alert
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Berhasil");
        info.setHeaderText(null);
        info.setContentText("Data pasien berhasil disimpan.");
        info.showAndWait();
    }

    // [Pertemuan 14] Kembalikan isi form ke data terakhir yang tersimpan
    private void resetForm(Label statusLabel) {
        namaField.setText(pasien.getNama());
        nomorField.setText(pasien.nomorPasien);
        keluhanBox.setValue(pasien.keluhan);

        statusLabel.setText("Form dikembalikan ke data tersimpan.");
    }

    // [Pertemuan 14] Dialog peringatan yang bisa dipakai ulang (judul + pesan beda-beda)
    private void tampilkanPeringatan(String judul, String pesan) {
        Alert peringatan = new Alert(Alert.AlertType.WARNING);
        peringatan.setTitle(judul);
        peringatan.setHeaderText("Input tidak valid");
        peringatan.setContentText(pesan);
        peringatan.showAndWait(); // tunggu sampai user menutup dialog
    }

    // [Pertemuan 12] Tampilkan data pasien (setara tampilkanData)
    private void tampilkanData() {
        // Output aslinya tetap muncul di Output NetBeans
        pasien.tampilkanData();

        outputArea.appendText("=== DATA PASIEN ===\n");
        outputArea.appendText("Nama    : " + pasien.getNama() + "\n");
        outputArea.appendText("No.     : " + pasien.nomorPasien + "\n");
        outputArea.appendText("Keluhan : " + pasien.keluhan + "\n");
        outputArea.appendText("Peran   : " + pasien.getPeran() + "\n\n");
    }

    // [Pertemuan 12] Tampilkan kartu obat (setara tampilkanKtm)
    private void tampilkanKartu() {
        pasien.tampilkanKartuObat();

        outputArea.appendText("=== KARTU OBAT ===\n");
        outputArea.appendText("Nomor Kartu: " + pasien.nomorPasien + "\n\n");
    }

    // [Pertemuan 12] Tampilkan daftar jadwal obat (setara tampilkanMataKuliah)
    private void tampilkanJadwalObat() {
        dokter.tampilkanDaftarJadwal();

        outputArea.appendText("=== DAFTAR JADWAL OBAT ===\n");
        outputArea.appendText(jadwalParacetamol.getNamaObat() + " (jam "
                + jadwalParacetamol.getJam() + ".00)\n");
        outputArea.appendText(jadwalVitamin.getNamaObat() + " (jam "
                + jadwalVitamin.getJam() + ".00)\n\n");
    }

    // [Pertemuan 12] Dokter membantu pasien (setara tampilkanMengajar, konsep association)
    private void tampilkanKonsultasi() {
        dokter.konsultasi(pasien);

        outputArea.appendText(dokter.getNama() + " membantu mengatur jadwal obat untuk "
                + pasien.getNama() + ".\n\n");
    }

    // [Pertemuan 12] Kegiatan pasien (setara tampilkanKegiatan, implementasi interface Pengingat)
    private void tampilkanKegiatan() {
        pasien.lakukanPengingat();

        outputArea.appendText("Pengingat obat aktif untuk " + pasien.getNama() + ".\n\n");
    }

    // [Pertemuan 12] Jadwal dokter: memanggil method default interface yang di-override di Dokter
    private void tampilkanJadwalDokter() {
        dokter.tampilkanJadwal();

        outputArea.appendText("Jadwal dokter berhasil ditampilkan.\n");
        outputArea.appendText("Detail jadwal dapat dilihat pada Output NetBeans.\n\n");
    }

    // [Pertemuan 12] Atur pengingat + exception handling (setara beriNilai)
    private void aturPengingat(String namaObat, String inputJam) {
        // Nama obat tidak boleh kosong
        if (namaObat.trim().isEmpty()) {
            outputArea.appendText("Nama obat harus diisi.\n\n");
            // [Pertemuan 14] Tambahan dialog Alert supaya user langsung tahu
            tampilkanPeringatan("Validasi Form", "Nama obat harus diisi.");
            return;
        }

        try {
            // parseInt melempar NumberFormatException kalau input bukan angka
            int jam = Integer.parseInt(inputJam.trim());

            // aturPengingat() melempar WaktuMinumTidakValidException kalau jam di luar 0-23
            dokter.aturPengingat(namaObat.trim(), jam);

            outputArea.appendText(dokter.getNama() + " berhasil mengatur pengingat "
                    + namaObat.trim() + " jam " + jam + ".00 untuk "
                    + pasien.getNama() + ".\n\n");

            // [Pertemuan 14] Kosongkan kolom input setelah berhasil, biar bisa langsung input lagi
            obatField.clear();
            jamField.clear();

        } catch (NumberFormatException e) {
            outputArea.appendText("Input jam harus berupa angka.\n\n");
            // [Pertemuan 14] Alert untuk input yang bukan angka
            tampilkanPeringatan("Jam Tidak Valid", "Jam harus berupa bilangan bulat.");

        } catch (WaktuMinumTidakValidException e) {
            outputArea.appendText("Gagal mengatur pengingat: " + e.getMessage() + "\n\n");
            // [Pertemuan 14] Alert untuk jam di luar 0-23 (pesan dari exception)
            tampilkanPeringatan("Jam Tidak Valid", e.getMessage());
        }
    }

    // [Pertemuan 12] main() cuma memanggil launch() untuk menjalankan aplikasi JavaFX
    public static void main(String[] args) {
        launch(args);
    }
}
