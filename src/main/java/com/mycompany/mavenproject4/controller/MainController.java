package com.mycompany.mavenproject4.controller;

import com.mycompany.mavenproject4.model.*;
import com.mycompany.mavenproject4.view.MainView;
import javafx.scene.control.Alert;

public class MainController {
    private static final String PAKET_REGULER = "Reguler";
    private static final String PAKET_PREMIUM = "Premium";
    private static final int HARGA_REGULER = 200000;
    private static final int HARGA_PREMIUM = 350000;

    private Member member;
    private final Pelatih pelatih;
    private final MainView view;

    public MainController(Member member, Pelatih pelatih, MainView view) {
        this.member = member;
        this.pelatih = pelatih;
        this.view = view;
        view.setPilihanPaket(PAKET_REGULER, PAKET_PREMIUM);
        aturEvent();
        perbaruiInformasi();
        isiFormDariModel();
    }

    private void aturEvent() {
        view.getBtnSimpan().setOnAction(event -> simpanData());
        view.getBtnReset().setOnAction(event -> resetForm());
        view.getBtnData().setOnAction(event -> tampilkanData());
        view.getBtnKartu().setOnAction(event -> tampilkanKartu());
        view.getBtnPaket().setOnAction(event -> tampilkanDaftarPaket());
        view.getBtnMelatih().setOnAction(event -> tampilkanMelatih());
        view.getBtnKegiatan().setOnAction(event -> tampilkanKegiatan());
        view.getBtnJadwal().setOnAction(event -> tampilkanJadwal());
        view.getBtnNilai().setOnAction(event -> beriNilai());
        view.getNilaiField().setOnAction(event -> beriNilai());
        view.getBtnBersihkan().setOnAction(event -> view.clearOutput());
    }

    private void perbaruiInformasi() {
        view.tampilkanInformasi(member.getNama(), member.getIdMember(),
                member.getMembership().getNamaPaket(), member.getUmur(), member.getPeran());
    }

    private void isiFormDariModel() {
        view.isiForm(member.getNama(), member.getIdMember(),
                member.getMembership().getNamaPaket(), member.getUmur());
    }

    private void tampilkanMelatih() {
        pelatih.melatih(member);
        view.appendOutput(pelatih.getNama() + " melatih " + member.getNama() + ".\n\n");
    }

    private void tampilkanKegiatan() {
        member.lakukanKegiatan();
        view.appendOutput(member.getNama() + " sedang latihan di gym.\n\n");
    }

    private void tampilkanJadwal() {
        pelatih.tampilkanJadwal();
        view.appendOutput("Jadwal " + pelatih.getNama() + ": " + pelatih.getJadwal() + "\n\n");
    }

    private void simpanData() {
        String nama = view.getNamaInput().trim();
        String id = view.getIdInput().trim();
        String paket = view.getPaketInput();
        String umurText = view.getUmurInput().trim();

        if (nama.isEmpty() || id.isEmpty() || paket == null || umurText.isEmpty()) {
            tampilkanPeringatan("Validasi Form", "Semua kolom wajib diisi.");
            view.setStatus("Gagal: masih ada kolom kosong.");
            return;
        }

        if (!id.matches("\\d{8,15}")) {
            tampilkanPeringatan("ID Member Tidak Valid",
                    "ID Member harus berupa 8 sampai 15 digit angka.");
            view.setStatus("Gagal: format ID Member tidak valid.");
            return;
        }

        int umur;
        try {
            umur = Integer.parseInt(umurText);
        } catch (NumberFormatException e) {
            tampilkanPeringatan("Umur Tidak Valid", "Umur harus berupa bilangan bulat.");
            view.setStatus("Gagal: umur bukan angka bulat.");
            return;
        }

        if (umur < 16 || umur > 100) {
            tampilkanPeringatan("Umur Tidak Valid", "Umur harus di antara 16 dan 100 tahun.");
            view.setStatus("Gagal: umur di luar batas.");
            return;
        }

        // Objek baru; kartu member ikut dibuat ulang dari ID baru
        String noHp = member.getNoHp();
        int durasi = member.getMembership().getDurasi();

        if (paket.equals(PAKET_PREMIUM)) {
            member = new MemberPremium(id, nama, umur, noHp,
                    new Membership(paket, durasi, HARGA_PREMIUM), "Sauna, kelas yoga");
        } else {
            member = new MemberReguler(id, nama, umur, noHp,
                    new Membership(paket, durasi, HARGA_REGULER), "Alat gym", 0);
        }

        perbaruiInformasi();
        view.setStatus("Data berhasil disimpan.");
        view.appendOutput("Data member " + nama + " berhasil diperbarui.\n\n");

        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                "Data member berhasil diperbarui.");
    }

    private void resetForm() {
        isiFormDariModel();
        view.setStatus("Form dikembalikan ke data tersimpan.");
    }

    private void tampilkanPeringatan(String judul, String pesan) {
        view.tampilkanAlert(Alert.AlertType.WARNING, judul, pesan);
    }

    private void tampilkanData() {
        Integer nilai = member.getNilaiLatihan();
        view.appendOutput("=== DATA MEMBER GYM ===\n"
                + "ID Member : " + member.getIdMember() + "\n"
                + "Nama      : " + member.getNama() + "\n"
                + "Umur      : " + member.getUmur() + " tahun\n"
                + "No HP     : " + member.getNoHp() + "\n"
                + "Paket     : " + member.getMembership().getNamaPaket() + "\n"
                + "Durasi    : " + member.getMembership().getDurasi() + " bulan\n"
                + "Nilai     : " + (nilai == null ? "belum dinilai" : nilai) + "\n\n");
    }

    private void tampilkanKartu() {
        view.appendOutput("=== KARTU MEMBER ===\n"
                + "Nomor Kartu : " + member.getKartu().getNomorKartu() + "\n"
                + "Nama        : " + member.getNama() + "\n"
                + "Peran       : " + member.getPeran() + "\n\n");
    }

    private void tampilkanDaftarPaket() {
        view.appendOutput("=== DAFTAR PAKET ===\n"
                + "Reguler : Rp" + HARGA_REGULER + "/bulan (alat gym)\n"
                + "Premium : Rp" + HARGA_PREMIUM + "/bulan (alat gym, sauna, kelas yoga)\n\n");
    }

    private void beriNilai() {
        try {
            int nilai = Integer.parseInt(view.getNilaiInput().trim());
            pelatih.beriNilai(member, nilai);
            view.appendOutput("Pelatih " + pelatih.getNama() + " memberi nilai "
                    + nilai + " kepada " + member.getNama() + ".\n\n");
            view.clearNilaiInput();
        } catch (NumberFormatException e) {
            tampilkanPeringatan("Nilai Tidak Valid",
                    "Nilai harus berupa angka bulat 0 sampai 100.");
            view.appendOutput("Input nilai harus berupa angka.\n\n");
        } catch (NilaiTidakValidException e) {
            tampilkanPeringatan("Nilai Tidak Valid", e.getMessage());
            view.appendOutput("Gagal memberi nilai: " + e.getMessage() + "\n\n");
        }
    }
}
