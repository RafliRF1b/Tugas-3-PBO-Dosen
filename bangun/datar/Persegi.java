package bangun.datar;

public class Persegi extends BangunDatar {
    public double sisi;
    
    public Persegi(double sisi) {
        this.sisi = sisi;
    }
    
    public double hitungKeliling() {
        return 4 * sisi;
    }
    
    public double hitungLuas() {
        return sisi * sisi;
    }
}