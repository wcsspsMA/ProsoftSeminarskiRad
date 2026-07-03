/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.component;

import domain.BillItem;
import domain.Sector;
import domain.TicketType;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Korisnik
 */
public class BillItemTableModel extends AbstractTableModel{
    
    private final List<BillItem> billItems;
    private final String[] columnNames = new String[]{"Redni broj","Kolicina","Cena","Tip karte", "Sektor", "Iznos"};
    private final Class[] columnClass = new Class[]{Long.class,Integer.class,Double.class,TicketType.class, Sector.class, Double.class};

    public BillItemTableModel(List<BillItem> billItems) {
        this.billItems = billItems;
    }
    

    @Override
    public int getRowCount() {
        return billItems.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        BillItem billItem = billItems.get(rowIndex);
        switch(columnIndex){
            case 0:
                return billItem.getRb();
            case 1:
                return billItem.getQuantity();
            case 2:
                return billItem.getPrice();
            case 3:
                return billItem.getTicketType();
            case 4:
                return billItem.getSector();
            case 5:
                return billItem.getAmount();
            default:
                return null;
        }
    }
    
    @Override
    public String getColumnName(int column) {
        return columnNames[column]; 
    }
    
    public void addBillItem(BillItem bi) {
        billItems.add(bi);
        int lastIndex = billItems.size()-1;
        fireTableRowsInserted(lastIndex, lastIndex);
    }
    
    public void removeBillItem(int row) {
        billItems.remove(row);
        for (int i = 0; i < billItems.size(); i++) {
            billItems.get(i).setRb((long)i + 1);
        }

        fireTableDataChanged();
    }

    public BillItem getItem(int i) {
        return billItems.get(i);
    }
    
    public void clear() {
        billItems.clear();
        fireTableDataChanged();
    }

    public List<BillItem> getBillItems() {
        return billItems;
    }
    
    
}
