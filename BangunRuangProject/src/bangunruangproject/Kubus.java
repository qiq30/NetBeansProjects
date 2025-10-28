package bangunruangproject;

public class Kubus {
    
    private double volumeKubus;
    private double luasPermukaanKubus;
    
    public double getVolumeKubus() {
        return volumeKubus;
    }
    
    public void setVolumeKubus(double sisi) {
        this.volumeKubus = Math.pow(sisi, 3);
    }
    
    public double getLuasPermukaanKubus() {
        return luasPermukaanKubus;
    }
    
    public void setLuasPermukaanKubus(double sisi) {
        this.luasPermukaanKubus = 6 * sisi * sisi;
    }
}
