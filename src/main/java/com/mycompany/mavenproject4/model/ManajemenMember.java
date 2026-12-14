/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject4.model;

import java.util.ArrayList;
import java.util.HashMap;
/**
 *
 * @author acer
 */
public class ManajemenMember {
    
 private final ArrayList<Member> daftarMember = new ArrayList<>();
    private final HashMap<String, String> statusPembayaran = new HashMap<>();

    public void tambahMember(Member member) {
        daftarMember.add(member);
        System.out.println("Member berhasil ditambahkan.");
    }

    public void tampilkanMember() {
        System.out.println("=== DAFTAR MEMBER GYM ===");

        for (Member member : daftarMember) {
            member.tampilkanData();
            System.out.println("----------------------");
        }

        System.out.println("Jumlah Member: " + daftarMember.size());
    }

    public void cariMember(String id) {
        for (Member member : daftarMember) {
            if (member.getIdMember().equals(id)) {
                member.tampilkanData();
                return;
            }
        }

        System.out.println("Member tidak ditemukan.");
    }

    public void hapusMember(String id) {
        boolean berhasil = daftarMember.removeIf(
            member -> member.getIdMember().equals(id)
        );

        if (berhasil) {
            statusPembayaran.remove(id);
            System.out.println("Member berhasil dihapus.");
        } else {
            System.out.println("Member tidak ditemukan.");
        }
    }

    public void tambahStatusPembayaran(String id, String status) {
        statusPembayaran.put(id, status);
    }

    public void tampilkanStatusPembayaran(String id) {
        System.out.println("Status Pembayaran: " +
            statusPembayaran.getOrDefault(id, "Belum ada data"));
    }
}
