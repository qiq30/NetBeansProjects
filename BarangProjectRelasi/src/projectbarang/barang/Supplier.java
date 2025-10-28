/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbarang.barang;

/**
 *
 * @author User
 */
public class Supplier {

    private int id_supplier;
    private String nama_supplier;
    // Anda bisa menambahkan field lain seperti alamat, telepon, dll.
    // Jika menambah field, jangan lupa buatkan getter & setter-nya juga.

    // --- GETTERS ---
    public int getId_supplier() {
        return id_supplier;
    }

    public String getNama_supplier() {
        return nama_supplier;
    }

    // --- SETTERS ---
    public void setId_supplier(int id_supplier) {
        this.id_supplier = id_supplier;
    }

    public void setNama_supplier(String nama_supplier) {
        this.nama_supplier = nama_supplier;
    }

    @Override
    public String toString() {
        return nama_supplier;
    }
}
