package tes2;

import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author User
 */
public class ContohClassObjekMethod {

    int nis;
    String nama, jurusan, sekolah, umur;

    void Masuk() {
        String NIS = JOptionPane.showInputDialog("NIS     : ");
        nis = Integer.parseInt(NIS); // Konversi string ke integer
        nama = JOptionPane.showInputDialog("Nama    : ");
        jurusan = JOptionPane.showInputDialog("Jurusan : ");
        sekolah = JOptionPane.showInputDialog("Sekolah : ");
        umur = JOptionPane.showInputDialog("Umur    : ");
    }

    void Keluar() {
        System.out.println("NIS     : " + nis);
        System.out.println("Nama    : " + nama);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("Sekolah : " + sekolah);
        System.out.println("Umur    : " + umur);
    }

    public static void main(String[] args) {
        ContohClassObjekMethod siswa = new ContohClassObjekMethod();
        siswa.Masuk(); // Memasukkan data
        siswa.Keluar(); // Menampilkan
    }

}
