/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbarang.barang;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author User
 */
public class BarangTableModel extends AbstractTableModel {

    private List<Barang> list = new ArrayList<>();

    public void setList(List<Barang> list) {
        this.list = list;
        fireTableDataChanged();
    }

    public Barang get(int row) {
        return list.get(row);
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 8; // No, ID, Nama, Kategori, Satuan, Supplier, Harga, Stok
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return rowIndex + 1;
            case 1:
                return list.get(rowIndex).getId_barang();
            case 2:
                return list.get(rowIndex).getNama_barang();
            case 3:
                return list.get(rowIndex).getKategori().getNama_kategori();
            case 4:
                return list.get(rowIndex).getSatuan().getNama_satuan();
            case 5:
                return list.get(rowIndex).getSupplier().getNama_supplier();
            case 6:
                return list.get(rowIndex).getHarga();
            case 7:
                return list.get(rowIndex).getStok();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "No";
            case 1:
                return "ID Barang";
            case 2:
                return "Nama Barang";
            case 3:
                return "Kategori";
            case 4:
                return "Satuan";
            case 5:
                return "Supplier";
            case 6:
                return "Harga";
            case 7:
                return "Stok";
            default:
                return null;
        }
    }
}
