package Inheritance;
import testPackage.Pegawai;

public class Dosen extends Pegawai {
    public String nidn;
    public int umur;

    public Dosen(String nip, String nama, double gaji, String nidn, int umur) {
        super(nip, nama, gaji);
        this.nidn = nidn;
        this.umur = umur;
    }

    public String getInfo() {
        return "NIDN : " + this.nidn + "\n" +
               "Umur : " + this.umur + "\n";
    }

    public String getAllInfo() {
        String info = super.getInfo();
        info += this.getInfo();

        return info;
    }
}