package com.mycompany.mavenproject4;

public class Mavenproject4 {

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
    }

    public static void main(String[] args) {
        Member member1 = new Member("GYM001", "Budi", "Premium", 3);
        Member member2 = new Member("GYM002", "Andi", "Regular", 1);

        member1.tampilkanInfo();

        System.out.println();

        member1.perpanjangMembership(2);

        System.out.println();

        member1.tampilkanInfo();

        System.out.println();

        member2.tampilkanInfo();
    }
}

