/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbarang.home;

import projectbarang.barang.KategoriView;
import java.awt.Frame;
import javax.swing.JOptionPane;
import projectbarang.barang.BarangView;
import projectbarang.barang.SatuanView;
import projectbarang.barang.SupplierView;

/**
 *
 * @author User
 */
public class HomeController {

    public void setFullScreen(HomeView hv) {
        try {
            hv.setExtendedState(Frame.MAXIMIZED_BOTH);
        } catch (Exception e) {
            System.out.println("Eror at HomeController-setFullScreen, details : " + e.toString());
            JOptionPane.showMessageDialog(hv, "Eror at HomeController-setFullScreen, details : " + e.toString());
        }
    }

    public void menuItemKeluar(HomeView hv) {
        try {
            int konfirmasi = JOptionPane.showConfirmDialog(hv, "Apakah anda yakin ingin keluar?",
                    "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_NO_OPTION) {
                JOptionPane.showMessageDialog(hv, "Terimakasih");
                System.exit(0);
            }
        } catch (Exception e) {
            System.out.println("Eror at HomeController-menuItemKeluarAction, details" + e.toString());
            JOptionPane.showMessageDialog(hv, "Eror at HomeController-menuItemKeluarAction, details" + e.toString());
        }
    }

    public void menuItemBarangAction(HomeView hv) {
        try {
            HomeView.menuItemBarang.setEnabled(false); // Sesuaikan dengan nama variabel baru
            BarangView bv = new BarangView();
            HomeView.panelHome.add(bv);
            bv.setVisible(true);
        } catch (Exception e) {
            System.out.println("Eror at HomeController-menuItemBarangAction, details : " + e.toString());
            JOptionPane.showMessageDialog(hv, "Eror at HomeController-menuItemBarangAction, details : " + e.toString());
        }
    }

    public void menuItemKategoriAction(HomeView hv) {
        try {
            // Nonaktifkan menu agar tidak bisa dibuka berkali-kali (opsional)
            HomeView.menuItemKategori.setEnabled(false);

            KategoriView kv = new KategoriView();
            HomeView.panelHome.add(kv);
            kv.setVisible(true);

            // Saat KategoriView ditutup, aktifkan kembali menu item nya
            kv.addPropertyChangeListener("closed", (evt) -> {
                HomeView.menuItemKategori.setEnabled(true);
            });

        } catch (Exception e) {
            JOptionPane.showMessageDialog(hv, "Gagal membuka form Kategori: " + e.toString());
        }
    }
    
    public void menuItemSatuanAction(HomeView hv) {
        try {
            // Nonaktifkan menu agar tidak bisa dibuka berkali-kali (opsional)
            HomeView.menuItemSatuan.setEnabled(false);

            SatuanView sv = new SatuanView();
            HomeView.panelHome.add(sv);
            sv.setVisible(true);

            // Saat KategoriView ditutup, aktifkan kembali menu item nya
            sv.addPropertyChangeListener("closed", (evt) -> {
                HomeView.menuItemSatuan.setEnabled(true);
            });

        } catch (Exception e) {
            JOptionPane.showMessageDialog(hv, "Gagal membuka form Kategori: " + e.toString());
        }
    }
    public void menuItemSupplierAction(HomeView hv) {
        try {
            // Nonaktifkan menu agar tidak bisa dibuka berkali-kali (opsional)
            HomeView.menuItemSupplier.setEnabled(false);

            SupplierView sp = new SupplierView();
            HomeView.panelHome.add(sp);
            sp.setVisible(true);

            // Saat KategoriView ditutup, aktifkan kembali menu item nya
            sp.addPropertyChangeListener("closed", (evt) -> {
                HomeView.menuItemSupplier.setEnabled(true);
            });

        } catch (Exception e) {
            JOptionPane.showMessageDialog(hv, "Gagal membuka form Kategori: " + e.toString());
        }
    }
}
