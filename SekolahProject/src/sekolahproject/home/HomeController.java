/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sekolahproject.home;

import java.awt.Frame;
import javax.swing.JOptionPane;
import sekolahproject.siswa.SiswaView;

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

    public void menuItemSiswaAction(HomeView hv) {
        try {
            HomeView.menuItemSiswa.setEnabled(false);
            SiswaView sv = new SiswaView();
            HomeView.panelHome.add(sv);
            sv.setVisible(true);
        } catch (Exception e) {
            System.out.println("Eror at HomeController-menuItemSiswaAction, details : " + e.toString());
            JOptionPane.showMessageDialog(hv, "Eror at HomeController-menuItemSiswaAction, details : " + e.toString());
        }
    }
}
