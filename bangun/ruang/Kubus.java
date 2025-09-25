package bangun.ruang;

public class Kubus extends BangunRuang {
    public double sisi;
    
    public Kubus(double sisi) {
        this.sisi = sisi;
    }
    
    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
    
    public double hitungLuasPermukaan() {
        return 6 * sisi * sisi;
    }
}