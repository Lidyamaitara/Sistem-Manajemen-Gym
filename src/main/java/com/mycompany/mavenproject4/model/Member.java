package com.mycompany.mavenproject4.model;

public class Member {
    private String idMember;
    private String nama;
    private int umur;
    private String noHp;
    private Membership membership;
    private final KartuMember kartu;
    private Integer nilaiLatihan; // null = belum dinilai

    public Member(String idMember, String nama, int umur, String noHp) {
        this.idMember = idMember;
        this.nama = nama;
        this.umur = umur;
        this.noHp = noHp;
        this.kartu = new KartuMember("KM-" + idMember);
    }

    public Member(String idMember, String nama, int umur, String noHp,
                  Membership membership) {
        this(idMember, nama, umur, noHp);
        this.membership = membership;
    }

    public String getIdMember() {
        return idMember;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        if (umur > 0) {
            this.umur = umur;
        }
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public KartuMember getKartu() {
        return kartu;
    }

    public Integer getNilaiLatihan() {
        return nilaiLatihan;
    }

    public void setNilaiLatihan(int nilaiLatihan) {
        this.nilaiLatihan = nilaiLatihan;
    }

    public String getPeran() {
        return "Member Gym";
    }

    public void tampilkanData() {
        System.out.println("ID Member: " + idMember);
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("No HP: " + noHp);

        kartu.tampilkanKartu();

        if (membership != null) {
            membership.tampilkanMembership();
        }
    }

    public void perpanjangMembership(int bulan)
            throws DurasiTidakValidException {
        if (membership == null) {
            throw new IllegalStateException("Membership belum dipilih.");
        }

        if (bulan <= 0) {
            throw new DurasiTidakValidException(
                    "Durasi perpanjangan harus lebih dari 0 bulan."
            );
        }

        membership.setDurasi(membership.getDurasi() + bulan);
        System.out.println("Membership berhasil diperpanjang.");
    }

    public void lakukanKegiatan() {
        System.out.println(nama + " sedang latihan di gym.");
    }
}
