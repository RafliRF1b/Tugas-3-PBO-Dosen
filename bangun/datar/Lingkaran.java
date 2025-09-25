package bangun.datar;

public class Lingkaran extends BangunDatar {
    public double jariJari;
    
    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }
    
    public double hitungKeliling() {
        return 2 * 3.14 * jariJari;
    }
    
    public double hitungLuas() {
        return 3.14 * jariJari * jariJari;
    }
}