package bangunruangproject;

public class Balok {

    private double volumeBalok;
    private double luasPermukaanBalok;

    public double getVolumeBalok() {
        return volumeBalok;
    }

    public void setVolumeBalok(double panjang, double lebar, double tinggi) {
        this.volumeBalok = panjang * lebar * tinggi;
    }

    public double getLuasPermukaanBalok() {
        return luasPermukaanBalok;
    }

    public void setLuasPermukaanBalok(double panjang, double lebar, double tinggi) {
        this.luasPermukaanBalok = 2 * (panjang * lebar + panjang * tinggi + lebar * tinggi);
    }
}
