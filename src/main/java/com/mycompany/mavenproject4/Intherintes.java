package com.mycompany.mavenproject4;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Intherintes {
    static class Member {
        String idMember;
        String nama;
        String jenisMembership;
        int durasiMembership;

        Member(String idMember, String nama, String jenisMembership, int durasiMembership) {
            this.idMember = idMember;
            this.nama = nama;
            this.jenisMembership = jenisMembership;
            this.durasiMembership = durasiMembership;
        }

        void tampilkanInfo() {
            System.out.println("=== DATA MEMBER GYM ===");
            System.out.println("ID Member        : " + idMember);
            System.out.println("Nama             : " + nama);
            System.out.println("Jenis Membership : " + jenisMembership);
            System.out.println("Durasi           : " + durasiMembership + " bulan");
        }

        void perpanjangMembership(int bulan) {
            durasiMembership = durasiMembership + bulan;
            System.out.println("Membership berhasil diperpanjang.");
        }

        int hitungBiaya() {
            return 0;
        }
    }

    static class MemberRegular extends Member {
        static final int BIAYA_PER_BULAN = 200000;

        MemberRegular(String idMember, String nama, int durasiMembership) {
            super(idMember, nama, "Regular", durasiMembership);
        }

        @Override
        void tampilkanInfo() {
            super.tampilkanInfo();
            System.out.println("Fasilitas        : Alat gym");
            System.out.println("Biaya Total      : Rp" + hitungBiaya());
        }

        @Override
        int hitungBiaya() {
            return durasiMembership * BIAYA_PER_BULAN;
        }
    }

    static class MemberPremium extends Member {
        static final int BIAYA_PER_BULAN = 350000;
        int sesiPersonalTrainer;

        MemberPremium(String idMember, String nama, int durasiMembership, int sesiPersonalTrainer) {
            super(idMember, nama, "Premium", durasiMembership);
            this.sesiPersonalTrainer = sesiPersonalTrainer;
        }

        @Override
        void tampilkanInfo() {
            super.tampilkanInfo();
            System.out.println("Fasilitas        : Alat gym, sauna, kelas yoga");
            System.out.println("Sesi PT          : " + sesiPersonalTrainer + " sesi");
            System.out.println("Biaya Total      : Rp" + hitungBiaya());
        }

        @Override
        void perpanjangMembership(int bulan) {
            super.perpanjangMembership(bulan);
            sesiPersonalTrainer += bulan * 2;
            System.out.println("Bonus " + (bulan * 2) + " sesi Personal Trainer ditambahkan!");
        }

        @Override
        int hitungBiaya() {
            return durasiMembership * BIAYA_PER_BULAN;
        }
    }

    public static void main(String[] args) {
        Member member1 = new MemberPremium("GYM001", "Budi", 3, 6);
        Member member2 = new MemberRegular("GYM002", "Andi", 1);

        member1.tampilkanInfo();

        System.out.println();

        member1.perpanjangMembership(2);

        System.out.println();

        member1.tampilkanInfo();

        System.out.println();

        member2.tampilkanInfo();

        System.out.println();

        member2.perpanjangMembership(3);

        System.out.println();

        member2.tampilkanInfo();
    }
}

