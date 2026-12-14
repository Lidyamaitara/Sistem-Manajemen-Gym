package com.mycompany.mavenproject4.model;

public class MemberReguler extends Member {
    private String fasilitas;
    private double biayaTambahan;

    public MemberReguler(String idMember, String nama, int umur, String noHp,
                         String fasilitas, double biayaTambahan) {
        super(idMember, nama, umur, noHp);
        this.fasilitas = fasilitas;
        this.biayaTambahan = biayaTambahan;
    }

    public MemberReguler(String idMember, String nama, int umur, String noHp,
      Membership membership, String fasilitas, double biayaTambahan) {
        super(idMember, nama, umur, noHp, membership);
        this.fasilitas = fasilitas;
        this.biayaTambahan = biayaTambahan;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    public double getBiayaTambahan() {
        return biayaTambahan;
    }

    public void setBiayaTambahan(double biayaTambahan) {
        if (biayaTambahan >= 0) {
            this.biayaTambahan = biayaTambahan;
        }
    }

    public void tampilkanFasilitas() {
        System.out.println("Jenis Member: Reguler");
        System.out.println("Fasilitas: " + fasilitas);
        System.out.println("Biaya Tambahan: Rp" + biayaTambahan);
    }

    public void tampilkanDataReguler() {
        tampilkanData();
        tampilkanFasilitas();
    }

    @Override
    public String getPeran() {
        return "Member Reguler";
    }
}
