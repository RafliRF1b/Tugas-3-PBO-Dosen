package bangun.ruang;

public class Tabung extends BangunRuang {
    public double jariJari;
    public double tinggi;
    
    public Tabung(double jariJari, double tinggi) {
        this.jariJari = jariJari;
        this.tinggi = tinggi;
    }
    
    public double hitungVolume() {
        return 3.14 * jariJari * jariJari * tinggi;
    }
    
    public double hitungLuasPermukaan() {
        double luasAlas = 3.14 * jariJari * jariJari;
        double kelilingAlas = 2 * 3.14 * jariJari;
        return (2 * luasAlas) + (kelilingAlas * tinggi);
    }
}