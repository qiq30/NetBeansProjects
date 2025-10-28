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

public class SupplierTableModel extends AbstractTableModel {

    private List<Supplier> list = new ArrayList<>();

    public void setList(List<Supplier> list) {
        this.list = list;
        fireTableDataChanged(); // Memberi tahu JTable bahwa data berubah
    }

    public Supplier get(int row) {
        return list.get(row);
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 3; // No, ID Supplier, Nama Supplier
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return rowIndex + 1;
            case 1:
                return list.get(rowIndex).getId_supplier();
            case 2:
                return list.get(rowIndex).getNama_supplier();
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
                return "ID Supplier";
            case 2:
                return "Nama Supplier";
            default:
                return null;
        }
    }
}
