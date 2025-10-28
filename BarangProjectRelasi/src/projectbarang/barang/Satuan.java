/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbarang.barang;

/**
 *
 * @author User
 */
public class Satuan {

    private int id_satuan;
    private String nama_satuan;

    // --- GETTERS ---
    public int getId_satuan() {
        return id_satuan;
    }

    public String getNama_satuan() {
        return nama_satuan;
    }

    // --- SETTERS ---
    public void setId_satuan(int id_satuan) {
        this.id_satuan = id_satuan;
    }

    public void setNama_satuan(String nama_satuan) {
        this.nama_satuan = nama_satuan;
    }

    @Override
    public String toString() {
        return nama_satuan;
    }
}
