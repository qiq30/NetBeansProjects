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

public class SupplierController {

    private final SupplierTableModel tableModel = new SupplierTableModel();

    // Method untuk memuat data ke tabel
    public void loadData(SupplierView kv) {
        try (Connection konek = koneksi.koneksiDB(); Statement stmt = konek.createStatement(); ResultSet rs = stmt.executeQuery("SELECT id_supplier, nama_supplier FROM supplier ORDER BY id_supplier ASC")) {

            List<Supplier> list = new ArrayList<>();
            while (rs.next()) {
                Supplier k = new Supplier();
                k.setId_supplier(rs.getInt("id_supplier"));
                k.setNama_supplier(rs.getString("nama_supplier"));
                list.add(k);
            }
            tableModel.setList(list);
        } catch (SQLException e) {
            System.err.println("Gagal memuat data supplier: " + e);
        }
    }

    // Method untuk mereset form
    public void refresh(SupplierView kv) {
        kv.textIdSupplier.setText("");
        kv.textNamaSupplier.setText("");
        kv.tableSupplier.clearSelection();
        kv.textNamaSupplier.setEnabled(false);
        kv.buttonSimpan.setEnabled(false);
        kv.buttonUbah.setEnabled(true);
        kv.buttonHapus.setEnabled(true);
        kv.buttonTambah.setEnabled(true);
        loadData(kv);
    }

    // Aksi saat tombol Tambah diklik
    public void buttonTambahAction(SupplierView kv) {
        kv.textIdSupplier.setText(""); // ID akan di-generate oleh database (AUTO_INCREMENT)
        kv.textNamaSupplier.setText("");
        kv.textNamaSupplier.setEnabled(true);
        kv.buttonSimpan.setEnabled(true);
        kv.buttonUbah.setEnabled(false);
        kv.buttonHapus.setEnabled(false);
        kv.buttonTambah.setEnabled(false);
        kv.textNamaSupplier.requestFocus();
    }

    // Aksi saat tombol Ubah diklik
    public void buttonUbahAction(SupplierView kv) {
        int row = kv.tableSupplier.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(kv, "Silahkan pilih data yang ingin diubah");
            return;
        }
        kv.textNamaSupplier.setEnabled(true);
        kv.buttonSimpan.setEnabled(true);
        kv.buttonHapus.setEnabled(false);
        kv.buttonUbah.setEnabled(false);
        kv.textNamaSupplier.requestFocus();
    }

    // Aksi saat tombol Hapus diklik
    public void buttonHapusAction(SupplierView kv) {
        int row = kv.tableSupplier.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(kv, "Silahkan pilih data yang ingin dihapus");
            return;
        }
        int id = Integer.parseInt(kv.textIdSupplier.getText());
        int konfirmasi = JOptionPane.showConfirmDialog(kv, "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try (Connection konek = koneksi.koneksiDB(); PreparedStatement ps = konek.prepareStatement("DELETE FROM supplier WHERE id_supplier = ?")) {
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
    public void buttonSimpanAction(SupplierView kv) {
        String nama = kv.textNamaSupplier.getText();
        String idText = kv.textIdSupplier.getText();

        if (nama.trim().isEmpty()) {
            JOptionPane.showMessageDialog(kv, "Nama supplier tidak boleh kosong!");
            return;
        }

        String sql;
        boolean isUpdate = !idText.isEmpty();

        if (isUpdate) {
            sql = "UPDATE supplier SET nama_supplier = ? WHERE id_supplier = ?";
        } else {
            sql = "INSERT INTO supplier (nama_supplier) VALUES (?)";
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
    public void tableSupplierAction(SupplierView kv) {
        kv.tableSupplier.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
            if (!e.getValueIsAdjusting()) {
                int row = kv.tableSupplier.getSelectedRow();
                if (row != -1) {
                    Supplier k = tableModel.get(row);
                    kv.textIdSupplier.setText(String.valueOf(k.getId_supplier()));
                    kv.textNamaSupplier.setText(k.getNama_supplier());
                    kv.buttonUbah.setEnabled(true);
                    kv.buttonHapus.setEnabled(true);
                }
            }
        });
    }

    // Method untuk menghubungkan controller dengan view saat pertama kali dibuka
    public void setView(SupplierView kv) {
        kv.tableSupplier.setModel(tableModel);
        // Anda bisa menambahkan method setUndecorated & setMaximum jika perlu
        refresh(kv);
        tableSupplierAction(kv);
    }
}
