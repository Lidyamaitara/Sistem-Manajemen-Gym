package com.mycompany.mavenproject4.model;

public class MemberPremium extends Member {
    private String fasilitas;

    public MemberPremium(String idMember, String nama, int umur, String noHp,
        String fasilitas) {
        super(idMember, nama, umur, noHp);
        this.fasilitas = fasilitas;
    }

    public MemberPremium(String idMember, String nama, int umur, String noHp,
       Membership membership, String fasilitas) {
        super(idMember, nama, umur, noHp, membership);
        this.fasilitas = fasilitas;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    @Override
    public String getPeran() {
        return "Member Premium";
    }

    public void tampilkanFasilitas() {
        System.out.println("Jenis Member: Premium");
        System.out.println("Fasilitas VIP: " + fasilitas);
    }

    public void tampilkanDataPremium() {
        tampilkanData();
        tampilkanFasilitas();
    }
}
