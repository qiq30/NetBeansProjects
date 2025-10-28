package bangunruangproject;

public class PersegiPanjang {
    
    private double luasPersegiPanjang;
    private double kelilingPersegiPanjang;
    
    public double getLuasPersegiPanjang() {
        return luasPersegiPanjang;
    }
    
    public void setLuasPersegiPanjang(double panjang, double lebar) {
        this.luasPersegiPanjang = panjang * lebar;
    }
    
    public double getKelilingPersegiPanjang() {
        return kelilingPersegiPanjang;
    }
    
    public void setKelilingPersegiPanjang(double panjang, double lebar) {
        this.kelilingPersegiPanjang = 2 * (panjang + lebar);
    }
}
