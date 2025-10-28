package bangunruangproject;

public class Lingkaran {
    
    private double luasLingkaran;
    private double kelilingLingkaran;
    
    public String getLuasLingkaran() {
        return String.format("%.2f", luasLingkaran);
    }
    
    public void setLuasLingkaran(double radius) {
        this.luasLingkaran = Math.PI * radius * radius;
    }
    
    public String getKelilingLingkaran() {
        return String.format("%.2f", kelilingLingkaran);
    }
    
    public void setKelilingLingkaran(double radius) {
        this.kelilingLingkaran = 2 * Math.PI * radius;
    }
}
