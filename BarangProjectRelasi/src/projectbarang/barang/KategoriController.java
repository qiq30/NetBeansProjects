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

public class KategoriController {

    private final KategoriTableModel tableModel = new KategoriTableModel();

    // Method untuk memuat data ke tabel
    public void loadData(KategoriView kv) {
        try (Connection konek = koneksi.koneksiDB(); Statement stmt = konek.createStatement(); ResultSet rs = stmt.executeQuery("SELECT id_kategori, nama_kategori FROM kategori ORDER BY id_kategori ASC")) {

            List<Kategori> list = new ArrayList<>();
            while (rs.next()) {
                Kategori k = new Kategori();
                k.setId_kategori(rs.getInt("id_kategori"));
                k.setNama_kategori(rs.getString("nama_kategori"));
                list.add(k);
            }
            tableModel.setList(list);
        } catch (SQLException e) {
            System.err.println("Gagal memuat data kategori: " + e);
        }
    }

    // Method untuk mereset form
    public void refresh(KategoriView kv) {
        kv.textIdKategori.setText("");
        kv.textNamaKategori.setText("");
        kv.tableKategori.clearSelection();
        kv.textNamaKategori.setEnabled(false);
        kv.buttonSimpan.setEnabled(false);
        kv.buttonUbah.setEnabled(true);
        kv.buttonHapus.setEnabled(true);
        kv.buttonTambah.setEnabled(true);
        loadData(kv);
    }

    // Aksi saat tombol Tambah diklik
    public void buttonTambahAction(KategoriView kv) {
        kv.textIdKategori.setText(""); // ID akan di-generate oleh database (AUTO_INCREMENT)
        kv.textNamaKategori.setText("");
        kv.textNamaKategori.setEnabled(true);
        kv.buttonSimpan.setEnabled(true);
        kv.buttonUbah.setEnabled(false);
        kv.buttonHapus.setEnabled(false);
        kv.buttonTambah.setEnabled(false);
        kv.textNamaKategori.requestFocus();
    }

    // Aksi saat tombol Ubah diklik
    public void buttonUbahAction(KategoriView kv) {
        int row = kv.tableKategori.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(kv, "Silahkan pilih data yang ingin diubah");
            return;
        }
        kv.textNamaKategori.setEnabled(true);
        kv.buttonSimpan.setEnabled(true);
        kv.buttonHapus.setEnabled(false);
        kv.buttonUbah.setEnabled(false);
        kv.textNamaKategori.requestFocus();
    }

    // Aksi saat tombol Hapus diklik
    public void buttonHapusAction(KategoriView kv) {
        int row = kv.tableKategori.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(kv, "Silahkan pilih data yang ingin dihapus");
            return;
        }
        int id = Integer.parseInt(kv.textIdKategori.getText());
        int konfirmasi = JOptionPane.showConfirmDialog(kv, "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try (Connection konek = koneksi.koneksiDB(); PreparedStatement ps = konek.prepareStatement("DELETE FROM kategori WHERE id_kategori = ?")) {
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
    public void buttonSimpanAction(KategoriView kv) {
        String nama = kv.textNamaKategori.getText();
        String idText = kv.textIdKategori.getText();

        if (nama.trim().isEmpty()) {
            JOptionPane.showMessageDialog(kv, "Nama kategori tidak boleh kosong!");
            return;
        }

        String sql;
        boolean isUpdate = !idText.isEmpty();

        if (isUpdate) {
            sql = "UPDATE kategori SET nama_kategori = ? WHERE id_kategori = ?";
        } else {
            sql = "INSERT INTO kategori (nama_kategori) VALUES (?)";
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
    public void tableKategoriAction(KategoriView kv) {
        kv.tableKategori.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
            if (!e.getValueIsAdjusting()) {
                int row = kv.tableKategori.getSelectedRow();
                if (row != -1) {
                    Kategori k = tableModel.get(row);
                    kv.textIdKategori.setText(String.valueOf(k.getId_kategori()));
                    kv.textNamaKategori.setText(k.getNama_kategori());
                    kv.buttonUbah.setEnabled(true);
                    kv.buttonHapus.setEnabled(true);
                }
            }
        });
    }

    // Method untuk menghubungkan controller dengan view saat pertama kali dibuka
    public void setView(KategoriView kv) {
        kv.tableKategori.setModel(tableModel);
        // Anda bisa menambahkan method setUndecorated & setMaximum jika perlu
        refresh(kv);
        tableKategoriAction(kv);
    }
}
