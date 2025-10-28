package bangunruangproject;


public class Persegi {
    
    private  double luasPersegi;
    private double kelilingPersegi;
    
    public double getLuasPersegi(){
        return luasPersegi;
    }
    
    public void  setLuasPersegi (double sisi){
        this.luasPersegi = sisi * sisi;
    }
    
    public double getKelilingPersegi(){
        return kelilingPersegi;
    }
    
    public void setKelilingPersegi(double sisi){
        this.kelilingPersegi = 4 * sisi;
    }
}
