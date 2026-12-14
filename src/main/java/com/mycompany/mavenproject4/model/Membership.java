package com.mycompany.mavenproject4.model;

public class Membership {
    private String namaPaket;
    private int durasi;
    private double harga;

    public Membership(String namaPaket, int durasi, double harga) {
        this.namaPaket = namaPaket;
        this.durasi = durasi;
        this.harga = harga;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public int getDurasi() {
        return durasi;
    }

    public void setDurasi(int durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        }
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        if (harga > 0) {
            this.harga = harga;
        }
    }

    public void tampilkanMembership() {
        System.out.println("Nama Paket: " + namaPaket);
        System.out.println("Durasi: " + durasi + " bulan");
        System.out.println("Harga: Rp" + harga);
    }
}
