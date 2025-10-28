/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbarang.barang;

import javax.swing.DefaultComboBoxModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.awt.HeadlessException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import projectbarang.home.HomeView;
import projectbarang.koneksi;

/**
 *
 * @author User
 */
public class BarangController {

    private final BarangTableModel tableModel = new BarangTableModel();
    private Connection konek;

    public void setMaximumFrame(BarangView bv) {
        try {
            bv.setMaximum(true);
        } catch (Exception e) {
            System.err.println("Error at BarangController-setMaximumFrame: " + e);
        }
    }

    public void setUndecorated(BarangView bv) {
        try {
            bv.putClientProperty("JInternalFrame.isPalette", Boolean.TRUE);
            BasicInternalFrameUI basicInternalFrameUI = (BasicInternalFrameUI) bv.getUI();
            basicInternalFrameUI.setNorthPane(null);
            bv.repaint();
        } catch (Exception e) {
            System.err.println("Error at BarangController-setUndecorated: " + e);
        }
    }

    public void setTableModel(BarangView bv) {
        try {
            bv.tableBarang.setModel(tableModel);
        } catch (Exception e) {
            System.err.println("Error at BarangController-setTableModel: " + e);
        }
    }

    public void loadKategori(BarangView bv) {
    try {
        konek = koneksi.koneksiDB();
        String sql = "SELECT * FROM kategori ORDER BY nama_kategori ASC";
        PreparedStatement ps = konek.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        // UBAH: Gunakan tipe Kategori, bukan String
        DefaultComboBoxModel<Kategori> model = new DefaultComboBoxModel<>();
        
        while (rs.next()) {
            // BUAT: Objek Kategori baru
            Kategori k = new Kategori();
            k.setId_kategori(rs.getInt("id_kategori"));
            k.setNama_kategori(rs.getString("nama_kategori"));
            
            // TAMBAHKAN: Objek utuh, bukan hanya namanya
            model.addElement(k);
        }
        bv.comboKategori.setModel(model);
    } catch (SQLException e) {
        System.err.println("Gagal memuat data kategori: " + e);
    }
}

public void loadSatuan(BarangView bv) {
    try {
        konek = koneksi.koneksiDB();
        String sql = "SELECT * FROM satuan ORDER BY nama_satuan ASC";
        PreparedStatement ps = konek.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        // UBAH: Gunakan tipe Satuan, bukan String
        DefaultComboBoxModel<Satuan> model = new DefaultComboBoxModel<>();
        
        while (rs.next()) {
            // BUAT: Objek Satuan baru
            Satuan s = new Satuan();
            s.setId_satuan(rs.getInt("id_satuan"));
            s.setNama_satuan(rs.getString("nama_satuan"));

            // TAMBAHKAN: Objek utuh
            model.addElement(s);
        }
        bv.comboSatuan.setModel(model);
    } catch (SQLException e) {
        System.err.println("Gagal memuat data satuan: " + e);
    }
}

public void loadSupplier(BarangView bv) {
    try {
        konek = koneksi.koneksiDB();
        String sql = "SELECT * FROM supplier ORDER BY nama_supplier ASC";
        PreparedStatement ps = konek.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        // UBAH: Gunakan tipe Supplier, bukan String
        DefaultComboBoxModel<Supplier> model = new DefaultComboBoxModel<>();

        while (rs.next()) {
            // BUAT: Objek Supplier baru
            Supplier sup = new Supplier();
            sup.setId_supplier(rs.getInt("id_supplier"));
            sup.setNama_supplier(rs.getString("nama_supplier"));
            
            // TAMBAHKAN: Objek utuh
            model.addElement(sup);
        }
        bv.comboSupplier.setModel(model);
    } catch (SQLException e) {
        System.err.println("Gagal memuat data supplier: " + e);
    }
}

    public void loadData(BarangView bv) {
        try {
            konek = koneksi.koneksiDB();
            String sql = "SELECT b.id_barang, b.nama_barang, b.harga, b.stok, "
                    + "k.id_kategori, k.nama_kategori, "
                    + "s.id_satuan, s.nama_satuan, "
                    + "sup.id_supplier, sup.nama_supplier "
                    + "FROM barang b "
                    + "JOIN kategori k ON b.id_kategori = k.id_kategori "
                    + "JOIN satuan s ON b.id_satuan = s.id_satuan "
                    + "JOIN supplier sup ON b.id_supplier = sup.id_supplier "
                    + "ORDER BY b.id_barang ASC";

            PreparedStatement ps = konek.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<Barang> list = new ArrayList<>();
            while (rs.next()) {
                Barang barang = new Barang();
                barang.setId_barang(rs.getString("id_barang"));
                barang.setNama_barang(rs.getString("nama_barang"));
                barang.setHarga(rs.getDouble("harga"));
                barang.setStok(rs.getInt("stok"));

                Kategori kategori = new Kategori();
                kategori.setId_kategori(rs.getInt("id_kategori"));
                kategori.setNama_kategori(rs.getString("nama_kategori"));
                barang.setKategori(kategori);

                Satuan satuan = new Satuan();
                satuan.setId_satuan(rs.getInt("id_satuan"));
                satuan.setNama_satuan(rs.getString("nama_satuan"));
                barang.setSatuan(satuan);

                Supplier supplier = new Supplier();
                supplier.setId_supplier(rs.getInt("id_supplier"));
                supplier.setNama_supplier(rs.getString("nama_supplier"));
                barang.setSupplier(supplier);

                list.add(barang);
            }
            tableModel.setList(list);
        } catch (SQLException e) {
            System.err.println("Error at BarangController-loadData: " + e);
        }
    }

    public void searchData(BarangView bv) {
    try {
        konek = koneksi.koneksiDB();
        String parameter;
        
        switch (bv.comboCari.getSelectedIndex()) {
            case 1:
                parameter = "b.nama_barang";
                break;
            case 2:
                parameter = "k.nama_kategori";
                break;
            case 3:
                parameter = "sup.nama_supplier";
                break;
            default: // Index 0 atau kasus lainnya
                parameter = "b.id_barang";
                break;
        }

        String keyword = bv.textCari.getText();

        String sql = "SELECT b.id_barang, b.nama_barang, b.harga, b.stok, "
                   + "k.id_kategori, k.nama_kategori, "
                   + "s.id_satuan, s.nama_satuan, "
                   + "sup.id_supplier, sup.nama_supplier "
                   + "FROM barang b "
                   + "JOIN kategori k ON b.id_kategori = k.id_kategori "
                   + "JOIN satuan s ON b.id_satuan = s.id_satuan "
                   + "JOIN supplier sup ON b.id_supplier = sup.id_supplier "
                   + "WHERE " + parameter + " LIKE ? "
                   + "ORDER BY b.id_barang ASC";

        PreparedStatement ps = konek.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();

        List<Barang> list = new ArrayList<>();
        while (rs.next()) {
            Barang barang = new Barang();
            barang.setId_barang(rs.getString("id_barang"));
            barang.setNama_barang(rs.getString("nama_barang"));
            barang.setHarga(rs.getDouble("harga"));
            barang.setStok(rs.getInt("stok"));

            Kategori kategori = new Kategori();
            kategori.setId_kategori(rs.getInt("id_kategori"));
            kategori.setNama_kategori(rs.getString("nama_kategori"));
            barang.setKategori(kategori);

            Satuan satuan = new Satuan();
            satuan.setId_satuan(rs.getInt("id_satuan"));
            satuan.setNama_satuan(rs.getString("nama_satuan"));
            barang.setSatuan(satuan);

            Supplier supplier = new Supplier();
            supplier.setId_supplier(rs.getInt("id_supplier"));
            supplier.setNama_supplier(rs.getString("nama_supplier"));
            barang.setSupplier(supplier);
            
            list.add(barang);
        }
        tableModel.setList(list);

    } catch (SQLException e) {
        System.err.println("Error at BarangController-searchData: " + e);
        JOptionPane.showMessageDialog(bv, "Terjadi kesalahan saat mencari data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    public void refresh(BarangView bv) {
        try {
            bv.labelStatus.setText("");
            bv.textIdBarang.setText("");
            bv.textNamaBarang.setText("");
            bv.textHarga.setText("");
            bv.textStok.setText("");
            bv.comboKategori.setSelectedIndex(0);
            bv.comboSatuan.setSelectedIndex(0);
            bv.comboSupplier.setSelectedIndex(0);
            bv.tableBarang.clearSelection();

            bv.textIdBarang.setEnabled(false);
            bv.textNamaBarang.setEnabled(false);
            bv.textHarga.setEnabled(false);
            bv.textStok.setEnabled(false);
            bv.comboKategori.setEnabled(false);
            bv.comboSatuan.setEnabled(false);
            bv.comboSupplier.setEnabled(false);
            bv.buttonSimpan.setEnabled(false);
            bv.buttonBatal.setEnabled(false);

            bv.buttonTambah.setEnabled(true);
            bv.buttonUbah.setEnabled(true);
            bv.buttonHapus.setEnabled(true);
            bv.buttonSegarkan.setEnabled(true);
            bv.buttonTutup.setEnabled(true);

            loadData(bv);
        } catch (Exception e) {
            System.err.println("Error at BarangController-refresh: " + e);
        }
    }

    public void tableBarangAction(BarangView bv) {
        bv.tableBarang.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int row = bv.tableBarang.getSelectedRow();
                    if (row != -1) {
                        Barang b = tableModel.get(row);
                        bv.textIdBarang.setText(b.getId_barang());
                        bv.textNamaBarang.setText(b.getNama_barang());
                        bv.textHarga.setText(String.valueOf(b.getHarga()));
                        bv.textStok.setText(String.valueOf(b.getStok()));
                        
                        // Set combo box sesuai data terpilih
                        for (int i = 0; i < bv.comboKategori.getItemCount(); i++) {
                            if (bv.comboKategori.getItemAt(i).getId_kategori() == b.getKategori().getId_kategori()) {
                                bv.comboKategori.setSelectedIndex(i);
                                break;
                            }
                        }
                        for (int i = 0; i < bv.comboSatuan.getItemCount(); i++) {
                             if (bv.comboSatuan.getItemAt(i).getId_satuan() == b.getSatuan().getId_satuan()) {
                                bv.comboSatuan.setSelectedIndex(i);
                                break;
                            }
                        }
                        for (int i = 0; i < bv.comboSupplier.getItemCount(); i++) {
                             if (bv.comboSupplier.getItemAt(i).getId_supplier() == b.getSupplier().getId_supplier()) {
                                bv.comboSupplier.setSelectedIndex(i);
                                break;
                            }
                        }
                    }
                }
            }
        });
    }

    private String getIdOtomatis(BarangView bv) {
        String id = "BRG-0001";
        try {
            konek = koneksi.koneksiDB();
            String sql = "SELECT id_barang FROM barang ORDER BY id_barang DESC LIMIT 1";
            PreparedStatement ps = konek.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String lastId = rs.getString("id_barang");
                int num = Integer.parseInt(lastId.substring(4)) + 1;
                id = String.format("BRG-%04d", num);
            }
        } catch (SQLException | NumberFormatException e) {
            System.err.println("Gagal membuat ID otomatis: " + e);
            id = "BRG-0001";
        }
        return id;
    }

    public void buttonTambahAction(BarangView bv) {
        try {
            refresh(bv);
            bv.labelStatus.setText("INSERT");
            bv.textIdBarang.setText(getIdOtomatis(bv));
            
            bv.textNamaBarang.setEnabled(true);
            bv.textHarga.setEnabled(true);
            bv.textStok.setEnabled(true);
            bv.comboKategori.setEnabled(true);
            bv.comboSatuan.setEnabled(true);
            bv.comboSupplier.setEnabled(true);
            bv.buttonSimpan.setEnabled(true);
            bv.buttonBatal.setEnabled(true);
            
            bv.buttonTambah.setEnabled(false);
            bv.buttonUbah.setEnabled(false);
            bv.buttonHapus.setEnabled(false);
            
            bv.textNamaBarang.requestFocus();
        } catch (Exception e) {
            System.err.println("Error at buttonTambahAction: " + e);
        }
    }

    public void buttonUbahAction(BarangView bv) {
        int row = bv.tableBarang.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(bv, "Silahkan pilih data yang ingin diubah");
        } else {
            bv.labelStatus.setText("UPDATE");
            bv.textIdBarang.setEnabled(false); // ID tidak bisa diubah
            
            bv.textNamaBarang.setEnabled(true);
            bv.textHarga.setEnabled(true);
            bv.textStok.setEnabled(true);
            bv.comboKategori.setEnabled(true);
            bv.comboSatuan.setEnabled(true);
            bv.comboSupplier.setEnabled(true);
            bv.buttonSimpan.setEnabled(true);
            bv.buttonBatal.setEnabled(true);
            
            bv.buttonTambah.setEnabled(false);
            bv.buttonUbah.setEnabled(false);
            bv.buttonHapus.setEnabled(false);
            
            bv.textNamaBarang.requestFocus();
        }
    }

    public void buttonHapusAction(BarangView bv) {
        int row = bv.tableBarang.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(bv, "Silahkan pilih data yang ingin dihapus", "Peringatan", JOptionPane.WARNING_MESSAGE);
        } else {
            String id = tableModel.get(row).getId_barang();
            int konfirmasi = JOptionPane.showConfirmDialog(bv, "Yakin ingin menghapus data " + id + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                try {
                    konek = koneksi.koneksiDB();
                    String sql = "DELETE FROM barang WHERE id_barang = ?";
                    PreparedStatement ps = konek.prepareStatement(sql);
                    ps.setString(1, id);
                    if (ps.executeUpdate() > 0) {
                        JOptionPane.showMessageDialog(bv, "Data berhasil dihapus");
                        refresh(bv);
                    } else {
                        JOptionPane.showMessageDialog(bv, "Data gagal dihapus", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException e) {
                    System.err.println("Error at buttonHapusAction: " + e);
                }
            }
        }
    }

    public void buttonSegarkanAction(BarangView bv) {
        refresh(bv);
        JOptionPane.showMessageDialog(bv, "Data berhasil disegarkan");
    }

    public void buttonTutupAction(BarangView bv) {
        bv.dispose();
        HomeView.menuItemBarang.setEnabled(true);
    }

    private boolean validasiData(BarangView bv) {
        if (bv.textNamaBarang.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(bv, "Nama barang tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (bv.textHarga.getText().trim().isEmpty() || !bv.textHarga.getText().matches("\\d+(\\.\\d+)?")) {
            JOptionPane.showMessageDialog(bv, "Harga tidak valid!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (bv.textStok.getText().trim().isEmpty() || !bv.textStok.getText().matches("\\d+")) {
            JOptionPane.showMessageDialog(bv, "Stok tidak valid!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public void buttonSimpanAction(BarangView bv) {
        if (!validasiData(bv)) {
            return;
        }
        
        try {
            konek = koneksi.koneksiDB();
            String sql;
            
            Kategori kat = (Kategori) bv.comboKategori.getSelectedItem();
            Satuan sat = (Satuan) bv.comboSatuan.getSelectedItem();
            Supplier sup = (Supplier) bv.comboSupplier.getSelectedItem();
            
            if (bv.labelStatus.getText().equals("INSERT")) {
                sql = "INSERT INTO barang (id_barang, nama_barang, id_kategori, id_satuan, id_supplier, harga, stok) VALUES (?, ?, ?, ?, ?, ?, ?)";
            } else {
                sql = "UPDATE barang SET nama_barang=?, id_kategori=?, id_satuan=?, id_supplier=?, harga=?, stok=? WHERE id_barang=?";
            }

            PreparedStatement ps = konek.prepareStatement(sql);
            
            if (bv.labelStatus.getText().equals("INSERT")) {
                ps.setString(1, bv.textIdBarang.getText());
                ps.setString(2, bv.textNamaBarang.getText());
                ps.setInt(3, kat.getId_kategori());
                ps.setInt(4, sat.getId_satuan());
                ps.setInt(5, sup.getId_supplier());
                ps.setDouble(6, Double.parseDouble(bv.textHarga.getText()));
                ps.setInt(7, Integer.parseInt(bv.textStok.getText()));
            } else { // UPDATE
                ps.setString(1, bv.textNamaBarang.getText());
                ps.setInt(2, kat.getId_kategori());
                ps.setInt(3, sat.getId_satuan());
                ps.setInt(4, sup.getId_supplier());
                ps.setDouble(5, Double.parseDouble(bv.textHarga.getText()));
                ps.setInt(6, Integer.parseInt(bv.textStok.getText()));
                ps.setString(7, bv.textIdBarang.getText());
            }

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(bv, "Data berhasil disimpan!");
                refresh(bv);
            } else {
                JOptionPane.showMessageDialog(bv, "Data gagal disimpan!", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException | HeadlessException | NumberFormatException e) {
            System.err.println("Error at buttonSimpanAction: " + e);
            JOptionPane.showMessageDialog(bv, "Terjadi kesalahan saat menyimpan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void buttonBatalAction(BarangView sv) {
        try {
            refresh(sv);
        } catch (Exception error) {
            System.err.println("Error at SiswaController-buttonBatalAction, details: " + error.toString());
            JOptionPane.showMessageDialog(sv,
                    "Terjadi kesalahan saat membatalkan operasi.\nSilakan coba lagi.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
