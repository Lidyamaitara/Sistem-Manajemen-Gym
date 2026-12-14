package com.mycompany.mavenproject4.model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Pelatih implements Penilai {
    private String idPelatih;
    private String nama;
    private String spesialisasi;
    private int pengalaman;

    public Pelatih(String idPelatih, String nama,
                   String spesialisasi, int pengalaman) {
        this.idPelatih = idPelatih;
        this.nama = nama;
        this.spesialisasi = spesialisasi;
        this.pengalaman = pengalaman;
    }

    public String getIdPelatih() {
        return idPelatih;
    }

    public void setIdPelatih(String idPelatih) {
        this.idPelatih = idPelatih;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    public void setSpesialisasi(String spesialisasi) {
        this.spesialisasi = spesialisasi;
    }

    public int getPengalaman() {
        return pengalaman;
    }

    public void setPengalaman(int pengalaman) {
        if (pengalaman >= 0) {
            this.pengalaman = pengalaman;
        }
    }

    @Override
    public void beriNilai(Member member, int nilai) throws NilaiTidakValidException {
        if (nilai < NILAI_MIN || nilai > NILAI_MAX) {
            throw new NilaiTidakValidException(
                    "Nilai harus di antara " + NILAI_MIN + " dan " + NILAI_MAX + ".");
        }
        member.setNilaiLatihan(nilai);
    }

    public void tampilkanDataPelatih() {
        System.out.println("ID Pelatih: " + idPelatih);
        System.out.println("Nama: " + nama);
        System.out.println("Spesialisasi: " + spesialisasi);
        System.out.println("Pengalaman: " + pengalaman + " tahun");
    }

    public void cekPengalaman() {
        try {
            if (pengalaman < 0) {
                throw new IllegalArgumentException("Pengalaman tidak valid!");
            }
            System.out.println("Data pengalaman valid.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Pengecekan selesai.");
        }
    }

    public void melatih(Member member) {
        System.out.println(nama + " melatih " + member.getNama() + ".");
    }

    public String getJadwal() {
        return "Senin, Rabu, Jumat pukul 16.00 - 20.00";
    }

    public void tampilkanJadwal() {
        System.out.println("Jadwal " + nama + ": " + getJadwal());
    }
}
