package bangun.ruang;

public class Prisma extends BangunRuang {
    public double alasSegitiga;
    public double tinggiSegitiga;
    public double tinggiPrisma;
    
    public Prisma(double alasSegitiga, double tinggiSegitiga, double tinggiPrisma) {
        this.alasSegitiga = alasSegitiga;
        this.tinggiSegitiga = tinggiSegitiga;
        this.tinggiPrisma = tinggiPrisma;
    }
    
    public double hitungVolume() {
        double luasAlas = (alasSegitiga * tinggiSegitiga) / 2;
        return luasAlas * tinggiPrisma;
    }
    
    public double hitungLuasPermukaan() {
        double luasAlas = (alasSegitiga * tinggiSegitiga) / 2;
        double sisiMiring = Math.sqrt(alasSegitiga*alasSegitiga + tinggiSegitiga*tinggiSegitiga);
        double kelilingAlas = alasSegitiga + tinggiSegitiga + sisiMiring;
        return (2 * luasAlas) + (kelilingAlas * tinggiPrisma);
    }
}