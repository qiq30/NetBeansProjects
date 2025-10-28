/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbarang.barang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import projectbarang.koneksi;

/**
 *
 * @author User
 */

public class SatuanController {

    private final SatuanTableModel tableModel = new SatuanTableModel();

    // Method untuk memuat data ke tabel
    public void loadData(SatuanView kv) {
        try (Connection konek = koneksi.koneksiDB(); Statement stmt = konek.createStatement(); ResultSet rs = stmt.executeQuery("SELECT id_satuan, nama_satuan FROM satuan ORDER BY id_satuan ASC")) {

            List<Satuan> list = new ArrayList<>();
            while (rs.next()) {
                Satuan k = new Satuan();
                k.setId_satuan(rs.getInt("id_satuan"));
                k.setNama_satuan(rs.getString("nama_satuan"));
                list.add(k);
            }
            tableModel.setList(list);
        } catch (SQLException e) {
            System.err.println("Gagal memuat data satuan: " + e);
        }
    }

    // Method untuk mereset form
    public void refresh(SatuanView kv) {
        kv.textIdSatuan.setText("");
        kv.textNamaSatuan.setText("");
        kv.tableSatuan.clearSelection();
        kv.textNamaSatuan.setEnabled(false);
        kv.buttonSimpan.setEnabled(false);
        kv.buttonUbah.setEnabled(true);
        kv.buttonHapus.setEnabled(true);
        kv.buttonTambah.setEnabled(true);
        loadData(kv);
    }

    // Aksi saat tombol Tambah diklik
    public void buttonTambahAction(SatuanView kv) {
        kv.textIdSatuan.setText(""); // ID akan di-generate oleh database (AUTO_INCREMENT)
        kv.textNamaSatuan.setText("");
        kv.textNamaSatuan.setEnabled(true);
        kv.buttonSimpan.setEnabled(true);
        kv.buttonUbah.setEnabled(false);
        kv.buttonHapus.setEnabled(false);
        kv.buttonTambah.setEnabled(false);
        kv.textNamaSatuan.requestFocus();
    }

    // Aksi saat tombol Ubah diklik
    public void buttonUbahAction(SatuanView kv) {
        int row = kv.tableSatuan.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(kv, "Silahkan pilih data yang ingin diubah");
            return;
        }
        kv.textNamaSatuan.setEnabled(true);
        kv.buttonSimpan.setEnabled(true);
        kv.buttonHapus.setEnabled(false);
        kv.buttonUbah.setEnabled(false);
        kv.textNamaSatuan.requestFocus();
    }

    // Aksi saat tombol Hapus diklik
    public void buttonHapusAction(SatuanView kv) {
        int row = kv.tableSatuan.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(kv, "Silahkan pilih data yang ingin dihapus");
            return;
        }
        int id = Integer.parseInt(kv.textIdSatuan.getText());
        int konfirmasi = JOptionPane.showConfirmDialog(kv, "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try (Connection konek = koneksi.koneksiDB(); PreparedStatement ps = konek.prepareStatement("DELETE FROM satuan WHERE id_satuan = ?")) {
                ps.setInt(1, id);
                if (ps.executeUpdate() > 0) {
                    JOptionPane.showMessageDialog(kv, "Data berhasil dihapus");
                    refresh(kv);
                }
            } catch (SQLException e) {
                System.err.println("Gagal menghapus data: " + e);
            }
        }
    }

    // Aksi saat tombol Simpan diklik
    public void buttonSimpanAction(SatuanView kv) {
        String nama = kv.textNamaSatuan.getText();
        String idText = kv.textIdSatuan.getText();

        if (nama.trim().isEmpty()) {
            JOptionPane.showMessageDialog(kv, "Nama satuan tidak boleh kosong!");
            return;
        }

        String sql;
        boolean isUpdate = !idText.isEmpty();

        if (isUpdate) {
            sql = "UPDATE satuan SET nama_satuan = ? WHERE id_satuan = ?";
        } else {
            sql = "INSERT INTO satuan (nama_satuan) VALUES (?)";
        }

        try (Connection konek = koneksi.koneksiDB(); PreparedStatement ps = konek.prepareStatement(sql)) {
            ps.setString(1, nama);
            if (isUpdate) {
                ps.setInt(2, Integer.parseInt(idText));
            }

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(kv, "Data berhasil disimpan");
                refresh(kv);
            }
        } catch (SQLException e) {
            System.err.println("Gagal menyimpan data: " + e);
        }
    }

    // Aksi saat baris tabel diklik
    public void tableSatuanAction(SatuanView kv) {
        kv.tableSatuan.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
            if (!e.getValueIsAdjusting()) {
                int row = kv.tableSatuan.getSelectedRow();
                if (row != -1) {
                    Satuan k = tableModel.get(row);
                    kv.textIdSatuan.setText(String.valueOf(k.getId_satuan()));
                    kv.textNamaSatuan.setText(k.getNama_satuan());
                    kv.buttonUbah.setEnabled(true);
                    kv.buttonHapus.setEnabled(true);
                }
            }
        });
    }

    // Method untuk menghubungkan controller dengan view saat pertama kali dibuka
    public void setView(SatuanView kv) {
        kv.tableSatuan.setModel(tableModel);
        // Anda bisa menambahkan method setUndecorated & setMaximum jika perlu
        refresh(kv);
        tableSatuanAction(kv);
    }
}
