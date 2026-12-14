package com.mycompany.mavenproject4;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Privat {
    static class Member {
        String id, nama;
        int durasi;

        Member(String id, String nama, int durasi) {
            this.id = id;
            this.nama = nama;
            this.durasi = durasi;
        }

        void info() {
            System.out.println("ID: " + id + " | Nama: " + nama + " | Durasi: " + durasi + " bulan");
        }
    }

    static class MemberVIP extends Member {
        String bonus;

        MemberVIP(String id, String nama, int durasi, String bonus) {
            super(id, nama, durasi);
            this.bonus = bonus;
        }

        @Override
        void info() {
            super.info();
            System.out.println("Bonus VIP: " + bonus);
        }
    }

    public static void main(String[] args) {
        Member m1 = new Member("G01", "Andi", 1);
        MemberVIP m2 = new MemberVIP("G02", "Budi", 3, "Free Personal Trainer");

        m1.info();
        System.out.println();
        m2.info();
    }
}
