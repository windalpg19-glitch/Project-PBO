package com.mycompany.sistempengingatobat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MainView {

    private final BorderPane root;

    // label info
    private final Label namaInfo = new Label();
    private final Label nomorInfo = new Label();
    private final Label keluhanInfo = new Label();
    private final Label peranInfo = new Label();

    // form input
    private final TextField namaField = new TextField();
    private final TextField nomorField = new TextField();
    private final ComboBox<String> keluhanBox = new ComboBox<>();

    // input jadwal
    private final TextField obatField = new TextField();
    private final TextField jamField = new TextField();

    private final TextArea outputArea = new TextArea();

    private final Label statusLabel = new Label("Lengkapi form, lalu tekan Simpan Data.");

    private final Button btnSimpan = new Button("Simpan Data");
    private final Button btnReset = new Button("Reset Form");
    private final Button btnData = new Button("Tampilkan Data");
    private final Button btnKartu = new Button("Tampilkan Kartu Obat");
    private final Button btnJadwalObat = new Button("Daftar Jadwal Obat");
    private final Button btnKonsultasi = new Button("Dokter Konsultasi");
    private final Button btnKegiatan = new Button("Kegiatan Pasien");
    private final Button btnJadwalDokter = new Button("Jadwal Dokter");
    private final Button btnAtur = new Button("Atur Pengingat");
    private final Button btnBersihkan = new Button("Bersihkan Output");

    public MainView() {

        root = new BorderPane();
        root.setStyle("-fx-background-color: #F3F6FA;");

        // header
        Label brand = new Label("PORTAL KESEHATAN");
        brand.setStyle("-fx-text-fill: #99F6E4; -fx-font-size: 11px; -fx-font-weight: bold;");

        Label title = new Label("Sistem Pengingat Obat");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 23px; -fx-font-weight: bold;");

        Label subtitle = new Label("Pengelolaan Data Pasien dan Jadwal Minum Obat");
        subtitle.setStyle("-fx-text-fill: #D4E4EC; -fx-font-size: 12px;");

        VBox header = new VBox(7, brand, title, subtitle);
        header.setPadding(new Insets(24));
        header.setStyle("-fx-background-color: #153B50; -fx-background-radius: 14;");

        // info pasien
        VBox infoCard = buatKartu("INFORMASI PASIEN");
        GridPane dataGrid = new GridPane();
        dataGrid.setHgap(18);
        dataGrid.setVgap(12);
        tambahBarisInfo(dataGrid, 0, "Nama", namaInfo);
        tambahBarisInfo(dataGrid, 1, "No. Pasien", nomorInfo);
        tambahBarisInfo(dataGrid, 2, "Keluhan", keluhanInfo);
        tambahBarisInfo(dataGrid, 3, "Peran", peranInfo);
        infoCard.getChildren().add(dataGrid);

        // form
        VBox formCard = buatKartu("FORM INPUT PASIEN");

        namaField.setPromptText("Masukkan nama pasien");
        nomorField.setPromptText("Contoh: OBT001");
        keluhanBox.getItems().addAll("Demam", "Batuk", "Flu", "Alergi", "Sakit kepala");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(12);
        ColumnConstraints labelColumn = new ColumnConstraints(120);
        ColumnConstraints inputColumn = new ColumnConstraints();
        inputColumn.setHgrow(Priority.ALWAYS);
        formGrid.getColumnConstraints().addAll(labelColumn, inputColumn);
        formGrid.addRow(0, new Label("Nama:"), namaField);
        formGrid.addRow(1, new Label("No. Pasien:"), nomorField);
        formGrid.addRow(2, new Label("Keluhan:"), keluhanBox);

        namaField.setMaxWidth(Double.MAX_VALUE);
        nomorField.setMaxWidth(Double.MAX_VALUE);
        keluhanBox.setMaxWidth(Double.MAX_VALUE);
        aturGayaInput(namaField);
        aturGayaInput(nomorField);
        aturGayaInput(keluhanBox);

        btnSimpan.setStyle("-fx-background-color: #0D9488; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 9 18;");
        btnReset.setStyle("-fx-background-color: #E2E8F0; -fx-text-fill: #334155;"
                + "-fx-background-radius: 8; -fx-padding: 9 18;");

        statusLabel.setWrapText(true);
        statusLabel.setStyle("-fx-text-fill: #0F766E; -fx-background-color: #EAF7F5;"
                + "-fx-background-radius: 8; -fx-padding: 9;");

        HBox formButtons = new HBox(10, btnSimpan, btnReset);
        formCard.getChildren().addAll(formGrid, formButtons, statusLabel);

        // tombol aksi
        VBox aksiCard = buatKartu("AKTIVITAS PENGINGAT OBAT");
        FlowPane actionButtons = new FlowPane(8, 8);
        actionButtons.getChildren().addAll(btnData, btnKartu, btnJadwalObat,
                btnKonsultasi, btnKegiatan, btnJadwalDokter);
        aturGayaTombol(btnData);
        aturGayaTombol(btnKartu);
        aturGayaTombol(btnJadwalObat);
        aturGayaTombol(btnKonsultasi);
        aturGayaTombol(btnKegiatan);
        aturGayaTombol(btnJadwalDokter);

        obatField.setPromptText("Nama obat");
        obatField.setPrefWidth(160);
        jamField.setPromptText("Jam minum 0 - 23");
        jamField.setPrefWidth(170);
        aturGayaInput(obatField);
        aturGayaInput(jamField);
        aturGayaTombol(btnAtur);

        HBox jadwalRow = new HBox(10, new Label("Jadwal baru:"), obatField, jamField, btnAtur);
        jadwalRow.setAlignment(Pos.CENTER_LEFT);
        aksiCard.getChildren().addAll(actionButtons, jadwalRow);

        // output
        VBox outputCard = buatKartu("OUTPUT PROGRAM");
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(7);
        outputArea.setStyle("-fx-control-inner-background: #F8FAFC; -fx-border-color: #E2E8F0;"
                + "-fx-border-radius: 8; -fx-background-radius: 8;");
        aturGayaTombol(btnBersihkan);
        outputCard.getChildren().addAll(outputArea, btnBersihkan);

        VBox content = new VBox(16, header, infoCard, formCard, aksiCard, outputCard);
        content.setPadding(new Insets(22));
        content.setMaxWidth(1000);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: #F3F6FA; -fx-background-color: #F3F6FA;");

        root.setCenter(scrollPane);
    }

    // method bantu styling

    private VBox buatKartu(String judul) {
        VBox card = new VBox(14);
        card.setPadding(new Insets(18));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 14;"
                + "-fx-border-color: #E2E8F0; -fx-border-radius: 14;"
                + "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06),10,0,0,3);");
        Label heading = new Label(judul);
        heading.setStyle("-fx-text-fill: #153B50; -fx-font-size: 14px; -fx-font-weight: bold;");
        card.getChildren().add(heading);
        return card;
    }

    private void tambahBarisInfo(GridPane grid, int baris, String teks, Label value) {
        Label label = new Label(teks);
        label.setStyle("-fx-text-fill: #64748B; -fx-font-weight: bold;");
        value.setStyle("-fx-text-fill: #153B50; -fx-font-weight: bold;");
        grid.addRow(baris, label, value);
    }

    private void aturGayaInput(Control input) {
        input.setStyle("-fx-background-color: #F8FAFC; -fx-border-color: #CBD5E1;"
                + "-fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 8;");
    }

    private void aturGayaTombol(Button tombol) {
        tombol.setStyle("-fx-background-color: #EAF2F8; -fx-text-fill: #153B50;"
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 9 14;");
    }

    // dipakai controller

    public Parent getRoot() {
        return root;
    }

    public String getNamaInput() { return namaField.getText(); }
    public String getNomorInput() { return nomorField.getText(); }
    public String getKeluhanInput() { return keluhanBox.getValue(); }
    public String getObatInput() { return obatField.getText(); }
    public String getJamInput() { return jamField.getText(); }

    public void tampilkanInformasi(String nama, String nomor, String keluhan, String peran) {
        namaInfo.setText(nama);
        nomorInfo.setText(nomor);
        keluhanInfo.setText(keluhan);
        peranInfo.setText(peran);
    }

    public void isiForm(String nama, String nomor, String keluhan) {
        namaField.setText(nama);
        nomorField.setText(nomor);
        keluhanBox.setValue(keluhan);
    }

    public void setStatus(String pesan) { statusLabel.setText(pesan); }
    public void appendOutput(String teks) { outputArea.appendText(teks); }
    public void clearOutput() { outputArea.clear(); }

    public void clearJadwalInput() {
        obatField.clear();
        jamField.clear();
    }

    public void tampilkanAlert(Alert.AlertType type, String judul, String pesan) {
        Alert alert = new Alert(type);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public Button getBtnSimpan() { return btnSimpan; }
    public Button getBtnReset() { return btnReset; }
    public Button getBtnData() { return btnData; }
    public Button getBtnKartu() { return btnKartu; }
    public Button getBtnJadwalObat() { return btnJadwalObat; }
    public Button getBtnKonsultasi() { return btnKonsultasi; }
    public Button getBtnKegiatan() { return btnKegiatan; }
    public Button getBtnJadwalDokter() { return btnJadwalDokter; }
    public Button getBtnAtur() { return btnAtur; }
    public Button getBtnBersihkan() { return btnBersihkan; }
    public TextField getJamField() { return jamField; }
}
