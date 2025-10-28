package bangunruangproject;

public class Tabung {
    
    private double volumeTabung;
    private double luasPermukaanTabung;
    
    public double getVolumeTabung() {
        return volumeTabung;
    }
    
    public void setVolumeTabung(double radius, double tinggi) {
        this.volumeTabung = Math.PI * radius * radius * tinggi;
    }
    
    public double getLuasPermukaanTabung() {
        return luasPermukaanTabung;
    }
    
    public void setLuasPermukaanTabung(double radius, double tinggi) {
        this.luasPermukaanTabung = 2 * Math.PI * radius * (radius + tinggi);
    }
}
