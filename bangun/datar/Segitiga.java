package bangun.datar;

public class Segitiga extends BangunDatar {
    public double alas;
    public double tinggi;
    
    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    public double hitungKeliling() {
        // Untuk sederhana, kita asumsikan segitiga siku-siku
        double sisiMiring = Math.sqrt(alas * alas + tinggi * tinggi);
        return alas + tinggi + sisiMiring;
    }
    
    public double hitungLuas() {
        return (alas * tinggi) / 2;
    }
}