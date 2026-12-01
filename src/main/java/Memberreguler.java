/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Memberreguler {
    public class MemberReguler extends Member {
    private String fasilitas;
    private double biayaTambahan;

    public MemberReguler(String nama, int umur, String noHp,
                         String fasilitas, double biayaTambahan) {
        super(nama, umur, noHp);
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
}
}
