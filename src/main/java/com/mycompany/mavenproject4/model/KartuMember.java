package com.mycompany.mavenproject4.model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */
public class KartuMember {
    private final String nomorKartu;

    public KartuMember(String nomorKartu) {
        this.nomorKartu = nomorKartu;
    }

    public String getNomorKartu() {
        return nomorKartu;
    }

    public void tampilkanKartu() {
        System.out.println("Nomor Kartu: " + nomorKartu);
    }
}
