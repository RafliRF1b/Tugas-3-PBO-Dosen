package bangun.ruang;

public class Balok extends BangunRuang {
    public double panjang;
    public double lebar;
    public double tinggi;
    
    public Balok(double panjang, double lebar, double tinggi) {
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }
    
    public double hitungVolume() {
        return panjang * lebar * tinggi;
    }
    
    public double hitungLuasPermukaan() {
        return 2 * (panjang*lebar + panjang*tinggi + lebar*tinggi);
    }
}