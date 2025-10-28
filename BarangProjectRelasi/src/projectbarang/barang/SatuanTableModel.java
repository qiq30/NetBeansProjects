/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbarang.barang;

/**
 *
 * @author User
 */
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class SatuanTableModel extends AbstractTableModel {

    private List<Satuan> list = new ArrayList<>();

    public void setList(List<Satuan> list) {
        this.list = list;
        fireTableDataChanged(); // Memberi tahu JTable bahwa data berubah
    }

    public Satuan get(int row) {
        return list.get(row);
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 3; // No, ID Satuan, Nama Satuan
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return rowIndex + 1;
            case 1:
                return list.get(rowIndex).getId_satuan();
            case 2:
                return list.get(rowIndex).getNama_satuan();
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
                return "ID Satuan";
            case 2:
                return "Nama Satuan";
            default:
                return null;
        }
    }
}
