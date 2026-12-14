public class MemberPremium extends Member {
    private String fasilitas;

    public MemberPremium(String nama, int umur, String noHp, String fasilitas) {
        super(nama, umur, noHp);
        this.fasilitas = fasilitas;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    public void tampilkanFasilitas() {
        System.out.println("Fasilitas VIP: " + fasilitas);
    }
}