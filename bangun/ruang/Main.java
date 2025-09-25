package bangun.ruang;
import bangun.datar.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM BANGUN DATAR DAN BANGUN RUANG ===");
        
        // BANGUN DATAR
        System.out.println("BANGUN DATAR:");
        System.out.println("-------------");
        
        // Persegi Panjang
        PersegiPanjang pp = new PersegiPanjang(5, 3);
        System.out.println("\n1. Persegi Panjang (5 x 3):");
        System.out.println("   Keliling: " + pp.hitungKeliling());
        System.out.println("   Luas: " + pp.hitungLuas());
        
        // Segitiga
        Segitiga segitiga = new Segitiga(4, 3);
        System.out.println("\n2. Segitiga (alas=4, tinggi=3):");
        System.out.println("   Keliling: " + segitiga.hitungKeliling());
        System.out.println("   Luas: " + segitiga.hitungLuas());
        
        // Lingkaran
        Lingkaran lingkaran = new Lingkaran(7);
        System.out.println("\n3. Lingkaran (jari-jari=7):");
        System.out.println("   Keliling: " + lingkaran.hitungKeliling());
        System.out.println("   Luas: " + lingkaran.hitungLuas());
        
        // Persegi
        Persegi persegi = new Persegi(4);
        System.out.println("\n4. Persegi (sisi=4):");
        System.out.println("   Keliling: " + persegi.hitungKeliling());
        System.out.println("   Luas: " + persegi.hitungLuas());
        
        // BANGUN RUANG
        System.out.println("\nBANGUN RUANG:");
        System.out.println("-------------");
        
        // Balok
        Balok balok = new Balok(5, 3, 4);
        System.out.println("\n5. Balok (5x3x4):");
        System.out.println("   Volume: " + balok.hitungVolume());
        System.out.println("   Luas Permukaan: " + balok.hitungLuasPermukaan());
        
        // Prisma
        Prisma prisma = new Prisma(3, 4, 6);
        System.out.println("\n6. Prisma Segitiga (alas=3, tinggi=4, tinggi prisma=6):");
        System.out.println("   Volume: " + prisma.hitungVolume());
        System.out.println("   Luas Permukaan: " + prisma.hitungLuasPermukaan());
        
        // Tabung
        Tabung tabung = new Tabung(7, 10);
        System.out.println("\n7. Tabung (jari-jari=7, tinggi=10):");
        System.out.println("   Volume: " + tabung.hitungVolume());
        System.out.println("   Luas Permukaan: " + tabung.hitungLuasPermukaan());
        
        // Kubus
        Kubus kubus = new Kubus(5);
        System.out.println("\n8. Kubus (sisi=5):");
        System.out.println("   Volume: " + kubus.hitungVolume());
        System.out.println("   Luas Permukaan: " + kubus.hitungLuasPermukaan());

    }
}