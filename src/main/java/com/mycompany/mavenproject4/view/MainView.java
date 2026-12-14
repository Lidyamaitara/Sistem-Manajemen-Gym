package com.mycompany.mavenproject4.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MainView {
    private final BorderPane root = new BorderPane();

    private final Label namaInfo = new Label();
    private final Label idInfo = new Label();
    private final Label paketInfo = new Label();
    private final Label umurInfo = new Label();
    private final Label peranInfo = new Label();

    private final TextField namaField = new TextField();
    private final TextField idField = new TextField();
    private final TextField umurField = new TextField();
    private final TextField nilaiField = new TextField();
    private final ComboBox<String> paketBox = new ComboBox<>();

    private final TextArea outputArea = new TextArea();
    private final Label statusLabel = new Label("Lengkapi form, lalu tekan Simpan Data.");

    private final Button btnSimpan = new Button("Simpan Data");
    private final Button btnReset = new Button("Reset Form");
    private final Button btnData = new Button("Tampilkan Data");
    private final Button btnKartu = new Button("Tampilkan Kartu Member");
    private final Button btnPaket = new Button("Daftar Paket");
    private final Button btnMelatih = new Button("Pelatih Melatih");
    private final Button btnKegiatan = new Button("Kegiatan Member");
    private final Button btnJadwal = new Button("Jadwal Pelatih");
    private final Button btnNilai = new Button("Beri Nilai");
    private final Button btnBersihkan = new Button("Bersihkan Output");

    public MainView() {
        root.setStyle("-fx-background-color: #F3F6FA;");

        // HEADER
        Label brand = new Label("PORTAL GYM");
        brand.setStyle("-fx-text-fill: #99F6E4; -fx-font-size: 11px; -fx-font-weight: bold;");
        Label title = new Label("Sistem Manajemen Gym");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 23px; -fx-font-weight: bold;");
        Label subtitle = new Label("Pengelolaan Data Member dan Aktivitas Gym");
        subtitle.setStyle("-fx-text-fill: #D4E4EC; -fx-font-size: 12px;");
        VBox header = new VBox(7, brand, title, subtitle);
        header.setPadding(new Insets(24));
        header.setStyle("-fx-background-color: #153B50; -fx-background-radius: 14;");

        // INFORMASI MEMBER
        VBox infoCard = buatKartu("INFORMASI MEMBER");
        GridPane dataGrid = new GridPane();
        dataGrid.setHgap(18);
        dataGrid.setVgap(12);
        tambahBarisInfo(dataGrid, 0, "Nama", namaInfo);
        tambahBarisInfo(dataGrid, 1, "ID Member", idInfo);
        tambahBarisInfo(dataGrid, 2, "Paket", paketInfo);
        tambahBarisInfo(dataGrid, 3, "Umur", umurInfo);
        tambahBarisInfo(dataGrid, 4, "Peran", peranInfo);
        infoCard.getChildren().add(dataGrid);

        // FORM INPUT
        VBox formCard = buatKartu("FORM INPUT MEMBER");
        namaField.setPromptText("Masukkan nama member");
        idField.setPromptText("Masukkan ID member (8-15 digit)");
        umurField.setPromptText("Masukkan umur");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(12);
        ColumnConstraints labelColumn = new ColumnConstraints(120);
        ColumnConstraints inputColumn = new ColumnConstraints();
        inputColumn.setHgrow(Priority.ALWAYS);
        formGrid.getColumnConstraints().addAll(labelColumn, inputColumn);
        formGrid.addRow(0, new Label("Nama:"), namaField);
        formGrid.addRow(1, new Label("ID Member:"), idField);
        formGrid.addRow(2, new Label("Paket:"), paketBox);
        formGrid.addRow(3, new Label("Umur:"), umurField);
        paketBox.setMaxWidth(Double.MAX_VALUE);
        for (Control input : new Control[]{namaField, idField, paketBox, umurField, nilaiField}) {
            aturGayaInput(input);
        }

        btnSimpan.setStyle("-fx-background-color: #0D9488; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 9 18;");
        btnReset.setStyle("-fx-background-color: #E2E8F0; -fx-text-fill: #334155;"
                + "-fx-background-radius: 8; -fx-padding: 9 18;");
        statusLabel.setWrapText(true);
        statusLabel.setStyle("-fx-text-fill: #0F766E; -fx-background-color: #EAF7F5;"
                + "-fx-background-radius: 8; -fx-padding: 9;");
        formCard.getChildren().addAll(formGrid, new HBox(10, btnSimpan, btnReset), statusLabel);

        // AKTIVITAS
        VBox aktivitasCard = buatKartu("AKTIVITAS MEMBER");
        FlowPane actionButtons = new FlowPane(8, 8,
                btnData, btnKartu, btnPaket, btnMelatih, btnKegiatan, btnJadwal);
        for (Button tombol : new Button[]{btnData, btnKartu, btnPaket, btnMelatih,
                btnKegiatan, btnJadwal, btnNilai, btnBersihkan}) {
            aturGayaTombol(tombol);
        }
        nilaiField.setPromptText("Masukkan nilai 0 - 100");
        nilaiField.setPrefWidth(200);
        HBox nilaiRow = new HBox(10, new Label("Nilai Latihan:"), nilaiField, btnNilai);
        nilaiRow.setAlignment(Pos.CENTER_LEFT);
        aktivitasCard.getChildren().addAll(actionButtons, nilaiRow);

        // OUTPUT
        VBox outputCard = buatKartu("OUTPUT PROGRAM");
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(7);
        outputArea.setStyle("-fx-control-inner-background: #F8FAFC;");
        outputCard.getChildren().addAll(outputArea, btnBersihkan);

        VBox content = new VBox(16, header, infoCard, formCard, aktivitasCard, outputCard);
        content.setPadding(new Insets(22));
        content.setMaxWidth(1000);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: #F3F6FA; -fx-background-color: #F3F6FA;");
        root.setCenter(scrollPane);
    }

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

    // KOMUNIKASI DENGAN CONTROLLER
    public Parent getRoot() { return root; }
    public String getNamaInput() { return namaField.getText(); }
    public String getIdInput() { return idField.getText(); }
    public String getPaketInput() { return paketBox.getValue(); }
    public String getUmurInput() { return umurField.getText(); }
    public String getNilaiInput() { return nilaiField.getText(); }

    public void setPilihanPaket(String... paket) { paketBox.getItems().setAll(paket); }

    public void tampilkanInformasi(String nama, String id, String paket, int umur, String peran) {
        namaInfo.setText(nama);
        idInfo.setText(id);
        paketInfo.setText(paket);
        umurInfo.setText(umur + " tahun");
        peranInfo.setText(peran);
    }

    public void isiForm(String nama, String id, String paket, int umur) {
        namaField.setText(nama);
        idField.setText(id);
        paketBox.setValue(paket);
        umurField.setText(String.valueOf(umur));
    }

    public void setStatus(String pesan) { statusLabel.setText(pesan); }
    public void appendOutput(String teks) { outputArea.appendText(teks); }
    public void clearOutput() { outputArea.clear(); }
    public void clearNilaiInput() { nilaiField.clear(); }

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
    public Button getBtnPaket() { return btnPaket; }
    public Button getBtnMelatih() { return btnMelatih; }
    public Button getBtnKegiatan() { return btnKegiatan; }
    public Button getBtnJadwal() { return btnJadwal; }
    public Button getBtnNilai() { return btnNilai; }
    public Button getBtnBersihkan() { return btnBersihkan; }
    public TextField getNilaiField() { return nilaiField; }
}
