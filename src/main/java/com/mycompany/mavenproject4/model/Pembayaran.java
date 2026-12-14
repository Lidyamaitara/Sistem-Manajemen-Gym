package com.mycompany.mavenproject4.model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Pembayaran {
    private String idPembayaran;
    private String namaMember;
    private String metodePembayaran;
    private double jumlahPembayaran;
    private String statusPembayaran;

    public Pembayaran(String idPembayaran, String namaMember,
                      String metodePembayaran, double jumlahPembayaran,
                      String statusPembayaran) {
        this.idPembayaran = idPembayaran;
        this.namaMember = namaMember;
        this.metodePembayaran = metodePembayaran;
        this.jumlahPembayaran = jumlahPembayaran;
        this.statusPembayaran = statusPembayaran;
    }

    public String getIdPembayaran() {
        return idPembayaran;
    }

    public void setIdPembayaran(String idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public String getNamaMember() {
        return namaMember;
    }

    public void setNamaMember(String namaMember) {
        this.namaMember = namaMember;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public double getJumlahPembayaran() {
        return jumlahPembayaran;
    }

    public void setJumlahPembayaran(double jumlahPembayaran) {
        if (jumlahPembayaran > 0) {
            this.jumlahPembayaran = jumlahPembayaran;
        }
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public void tampilkanPembayaran() {
        System.out.println("ID Pembayaran: " + idPembayaran);
        System.out.println("Nama Member: " + namaMember);
        System.out.println("Metode Pembayaran: " + metodePembayaran);
        System.out.println("Jumlah Pembayaran: Rp" + jumlahPembayaran);
        System.out.println("Status Pembayaran: " + statusPembayaran);
    }
}
