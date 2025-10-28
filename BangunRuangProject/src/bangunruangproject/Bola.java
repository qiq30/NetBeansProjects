package bangunruangproject;

public class Bola {
    
    private double volumeBola;
    private double luasPermukaanBola;
    
    public String getVolumeBola() {
        return String.format("%.2f", volumeBola);
    }
    
    public void setVolumeBola(double radius) {
        this.volumeBola = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }
    
    public String getLuasPermukaanBola() {
        return String.format("%.2f", luasPermukaanBola);
    }
    
    public void setLuasPermukaanBola(double radius) {
        this.luasPermukaanBola = 4 * Math.PI * Math.pow(radius, 2);
    }
}
