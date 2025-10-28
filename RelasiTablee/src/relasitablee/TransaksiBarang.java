/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package relasitablee;

import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author User
 */
public class TransaksiBarang extends javax.swing.JFrame {

    DefaultTableModel tabmode;

    /**
     * Creates new form TransaksiBarang
     */
    public TransaksiBarang() {
        initComponents();
        kodetbdetail();
        kodetbpelanggan();
        tampildata();
    }

    public void tampildata() {
        Object[] baris = {"Kode Faktur", "Kode Barang", "Nama Barang", "Harga Barang", "Kuantitas", "Tanggal", "Kode Pelanggan", "Nama Pelanggan"};
        tabmode = new DefaultTableModel(null, baris);
        Tabel.setModel(tabmode);

        String sql = "SELECT tb_detail.no_faktur, tb_barang.kode_barang, tb_barang.nama_barang, tb_barang.harga_barang, "
                + "tb_detail.qty, tb_transaksi.tgl, tb_pelanggan.name, tb_pelanggan.kode_pelanggan "
                + "FROM tb_transaksi "
                + "INNER JOIN tb_detail ON tb_detail.no_faktur = tb_transaksi.no_faktur "
                + "INNER JOIN tb_barang ON tb_barang.kode_barang = tb_detail.kode_barang "
                + "INNER JOIN tb_pelanggan ON tb_pelanggan.kode_pelanggan = tb_transaksi.kode_pelanggan;";

        try {
            java.sql.Connection konek = koneksi.koneksiDB(); // Panggil koneksi dengan benar
            java.sql.Statement stat = konek.createStatement();
            ResultSet res = stat.executeQuery(sql);
            while (res.next()) {
                String no_faktur = res.getString("no_faktur");
                String kode_barang = res.getString("kode_barang");
                String nama_barang = res.getString("nama_barang");
                String harga_barang = res.getString("harga_barang");
                String qty = res.getString("qty");
                String tgl = res.getDate("tgl").toString();
                String kode_pelanggan = res.getString("kode_pelanggan");
                String nama_pelanggan = res.getString("name");

                String[] data = {
                    no_faktur,
                    kode_barang,
                    nama_barang,
                    harga_barang,
                    qty,
                    tgl,
                    kode_pelanggan,
                    nama_pelanggan};
                tabmode.addRow(data);
            }
            konek.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Tampil", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void kodefaktur() {
        try {
            java.sql.Connection konek = koneksi.koneksiDB(); // Panggil koneksi dengan benar
            String sql = "SELECT "
                    + "tb_barang.kode_barang, "
                    + "tb_barang.nama_barang, "
                    + "tb_barang.harga_barang, "
                    + "tb_detail.qty "
                    + "FROM tb_detail "
                    + "JOIN tb_barang ON tb_detail.kode_barang = tb_barang.kode_barang "
                    + "WHERE tb_detail.no_faktur = '" + kodefaktur.getSelectedItem() + "'";

            java.sql.PreparedStatement stat = konek.prepareStatement(sql);
            ResultSet res = stat.executeQuery(sql);
            while (res.next()) {
                Object[] ob = new Object[5];
                ob[1] = res.getString(1);
                ob[2] = res.getString(2);
                ob[3] = res.getString(3);
                ob[4] = res.getString(4);

                kodebarang.setText((String) ob[1]);
                namabarangg.setText((String) ob[2]);
                hargabarangg.setText((String) ob[3]);
                kuantitas.setText((String) ob[4]);
                
            }
            res.close();
            stat.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Tampil KodeFaktur", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void kodetbdetail() {
        try {
            java.sql.Connection konek = koneksi.koneksiDB(); // Panggil koneksi dengan benar
            String sql = "SELECT no_faktur FROM tb_detail";
            java.sql.PreparedStatement stat = konek.prepareStatement(sql);
            ResultSet res = stat.executeQuery(sql);
            while (res.next()) {
                kodefaktur.addItem(res.getString("no_faktur"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Tampil Kode", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void kodepelanggan() {
        try {
            java.sql.Connection konek = koneksi.koneksiDB(); // Panggil koneksi dengan benar
            String sql = "SELECT tb_pelanggan.name "
                    + "FROM tb_pelanggan WHERE kode_pelanggan = "
                    + "'" + kodepelanggan.getSelectedItem() + "'";

            java.sql.PreparedStatement stat = konek.prepareStatement(sql);
            ResultSet res = stat.executeQuery(sql);
            while (res.next()) {
                Object[] ob = new Object[2];
                ob[1] = res.getString(1);

                namapelanggan.setText((String) ob[1]);
            }
            res.close();
            stat.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Tampil KodeFaktur", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void kodetbpelanggan() {
        try {
            java.sql.Connection konek = koneksi.koneksiDB(); // Panggil koneksi dengan benar
            String sql = "SELECT * FROM tb_pelanggan";
            java.sql.PreparedStatement stat = konek.prepareStatement(sql);
            ResultSet res = stat.executeQuery(sql);
            while (res.next()) {
                kodepelanggan.addItem(res.getString("kode_pelanggan"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Tampil Kode", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void reset() {
        kodefaktur.setSelectedIndex(0);
        kodepelanggan.setSelectedIndex(0);
        tanggal.setDate(null);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kodefaktur = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        namabarangg = new javax.swing.JTextField();
        hargabarangg = new javax.swing.JTextField();
        kuantitas = new javax.swing.JTextField();
        kodepelanggan = new javax.swing.JComboBox<>();
        namapelanggan = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabel = new javax.swing.JTable();
        reset = new javax.swing.JButton();
        save = new javax.swing.JButton();
        edit = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        tanggal = new com.toedter.calendar.JDateChooser();
        jLabel11 = new javax.swing.JLabel();
        btnPindah = new javax.swing.JButton();
        btnPindah2 = new javax.swing.JButton();
        btnPindah1 = new javax.swing.JButton();
        kodebarang = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        kodefaktur.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Faktur" }));
        kodefaktur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kodefakturActionPerformed(evt);
            }
        });

        jLabel1.setText("TRANSAKSI BARANG");

        jLabel2.setText("Kode Faktur");

        jLabel3.setText("Nama Barang");

        jLabel4.setText("Harga Barang");

        jLabel5.setText("Kuantitas");

        namabarangg.setEditable(false);

        hargabarangg.setEditable(false);

        kuantitas.setEditable(false);
        kuantitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kuantitasActionPerformed(evt);
            }
        });

        kodepelanggan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Pelanggan" }));
        kodepelanggan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kodepelangganActionPerformed(evt);
            }
        });

        namapelanggan.setEditable(false);

        jLabel7.setText("Nama Pelanggan");

        Tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        Tabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabelMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Tabel);

        reset.setText("RESET");
        reset.setEnabled(false);
        reset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                resetActionPerformed(evt);
            }
        });

        save.setText("SAVE");
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });

        edit.setText("EDIT");
        edit.setEnabled(false);
        edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editActionPerformed(evt);
            }
        });

        delete.setText("DELETE");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });

        jLabel8.setText("Tanggal");

        jLabel11.setText("Kode Pelanggan");

        btnPindah.setText("To Input");
        btnPindah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPindahActionPerformed(evt);
            }
        });

        btnPindah2.setText("To Detail");
        btnPindah2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPindah2ActionPerformed(evt);
            }
        });

        btnPindah1.setText("To Pelanggan");
        btnPindah1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPindah1ActionPerformed(evt);
            }
        });

        kodebarang.setEditable(false);

        jLabel6.setText("Kode Barang");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 869, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(80, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(kodefaktur, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel6))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(kodebarang)
                                    .addComponent(kodepelanggan, 0, 256, Short.MAX_VALUE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(edit, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(reset, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(delete)))
                .addGap(70, 70, 70))
            .addGroup(layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(save)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tanggal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(namapelanggan, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(kuantitas)
                            .addComponent(hargabarangg)
                            .addComponent(namabarangg, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnPindah)
                    .addComponent(btnPindah2)
                    .addComponent(btnPindah1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(169, 169, 169))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(delete))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kodefaktur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(edit))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kodepelanggan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(reset))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(btnPindah))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(kodebarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnPindah2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnPindah1)
                        .addGap(139, 139, 139)
                        .addComponent(save)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(namabarangg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(hargabarangg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(kuantitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(namapelanggan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))))
                .addContainerGap(82, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kuantitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kuantitasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kuantitasActionPerformed

    private void kodefakturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kodefakturActionPerformed
        // TODO add your handling code here:
        kodefaktur();
    }//GEN-LAST:event_kodefakturActionPerformed

    private void kodepelangganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kodepelangganActionPerformed
        // TODO add your handling code here:
        kodepelanggan();
    }//GEN-LAST:event_kodepelangganActionPerformed

    private void TabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabelMouseClicked
        // TODO add your handling code here:
//        int baris = Tabel.getSelectedRow();
//        if (baris != -1) {
//            String nama_barang = Tabel.getValueAt(baris, 2).toString();
//            String harga_barang = Tabel.getValueAt(baris, 3).toString();
//            String qty = Tabel.getValueAt(baris, 4).toString();
//            String dateStr = Tabel.getValueAt(baris, 5).toString();
//            String name = Tabel.getValueAt(baris, 7).toString();
//
//            namabarang.setText(nama_barang);
//            hargabarang.setText(harga_barang);
//            kuantitas.setText(qty);
//
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//            if (dateStr.matches("\\d{4}-\\d{2}-\\d{2}")) { // Contoh untuk MM-dd-yyyy
//                try {
//                    Date date = sdf.parse(dateStr);
//                    tanggal.setDate(date);
//                } catch (ParseException e) {
//                    JOptionPane.showMessageDialog(null, "Format tanggal salah: " + e.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
//                }
//            } else {
//                JOptionPane.showMessageDialog(null, "Data tanggal tidak valid: " + dateStr, "Peringatan", JOptionPane.WARNING_MESSAGE);
//            }
//            namapelanggan.setText(name);
//        }
    }//GEN-LAST:event_TabelMouseClicked

    private void resetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetActionPerformed
        // TODO add your handling code here:
        reset();
    }//GEN-LAST:event_resetActionPerformed

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
        // TODO add your handling code here:
        try {
            java.sql.Connection konek = koneksi.koneksiDB();

            java.util.Date tanggalUtil = tanggal.getDate();
            java.sql.Date tanggalSQL = new java.sql.Date(tanggalUtil.getTime());
            String sql = "INSERT INTO tb_transaksi (no_faktur, tgl, kode_pelanggan) VALUES (?, ?, ?)";
            java.sql.PreparedStatement pst = konek.prepareStatement(sql);
            pst.setString(1, kodefaktur.getSelectedItem().toString());
            pst.setDate(2, tanggalSQL);
            pst.setString(3, kodepelanggan.getSelectedItem().toString());

            pst.executeUpdate();
            pst.close();

            JOptionPane.showMessageDialog(null, "Berhasil Disimpan", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            tampildata();
            reset();
            konek.close();
        } catch (Exception e) {
        }
    }//GEN-LAST:event_saveActionPerformed

    private void editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editActionPerformed
        // TODO add your handling code here:
//        try {
//            java.sql.Connection konek = koneksi.koneksiDB();
//
//            java.util.Date tanggalUtil = tanggal.getDate();
//            java.sql.Date tanggalSQL = new java.sql.Date(tanggalUtil.getTime());
//
//            String sql = "UPDATE tb_transaksi SET tgl = ?";
//            java.sql.PreparedStatement pst = konek.prepareStatement(sql);
//            pst.setDate(1, tanggalSQL);
//
//            pst.executeUpdate();
//            pst.close();
//
//            JOptionPane.showMessageDialog(null, "Berhasil Diperbarui", "Informasi", JOptionPane.INFORMATION_MESSAGE);
//            tampildata();
//            reset();
//            konek.close();
//        } catch (Exception e) {
//        }
    }//GEN-LAST:event_editActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        // TODO add your handling code here:
        try {
            java.sql.Connection konek = koneksi.koneksiDB();

            String sql = "DELETE FROM tb_transaksi WHERE no_faktur = ?";
            java.sql.PreparedStatement pst = konek.prepareStatement(sql);
            pst.setString(1, kodefaktur.getSelectedItem().toString());

            pst.executeUpdate();
            pst.close();

            JOptionPane.showMessageDialog(null, "Berhasil Dihapus", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            tampildata();
            reset();
            konek.close();
        } catch (Exception e) {
        }
    }//GEN-LAST:event_deleteActionPerformed

    private void btnPindahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPindahActionPerformed
        // TODO add your handling code here:
        InputBarang second = new InputBarang();
        second.setVisible(true);

        // Menutup frame pertama (opsional)
        this.dispose();
    }//GEN-LAST:event_btnPindahActionPerformed

    private void btnPindah2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPindah2ActionPerformed
        // TODO add your handling code here:
        DetailBarang second = new DetailBarang();
        second.setVisible(true);

        // Menutup frame pertama (opsional)
        this.dispose();
    }//GEN-LAST:event_btnPindah2ActionPerformed

    private void btnPindah1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPindah1ActionPerformed
        // TODO add your handling code here:
        PelangganBarang second = new PelangganBarang();
        second.setVisible(true);

        // Menutup frame pertama (opsional)
        this.dispose();
    }//GEN-LAST:event_btnPindah1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TransaksiBarang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TransaksiBarang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TransaksiBarang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TransaksiBarang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TransaksiBarang().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Tabel;
    private javax.swing.JButton btnPindah;
    private javax.swing.JButton btnPindah1;
    private javax.swing.JButton btnPindah2;
    private javax.swing.JButton delete;
    private javax.swing.JButton edit;
    private javax.swing.JTextField hargabarangg;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField kodebarang;
    private javax.swing.JComboBox<String> kodefaktur;
    private javax.swing.JComboBox<String> kodepelanggan;
    private javax.swing.JTextField kuantitas;
    private javax.swing.JTextField namabarangg;
    private javax.swing.JTextField namapelanggan;
    private javax.swing.JButton reset;
    private javax.swing.JButton save;
    private com.toedter.calendar.JDateChooser tanggal;
    // End of variables declaration//GEN-END:variables
}
