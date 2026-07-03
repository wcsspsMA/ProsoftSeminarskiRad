/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.component;

import domain.Bill;
import domain.Person;
import domain.Track;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Korisnik
 */
public class BillTableModel extends AbstractTableModel{
    
    private final List<Bill> bills;
    private final String[] columnNames = new String[]{"ID","Ukupan iznos","Datum Kupovine","Popust", "Trka", "Kupac"};
    private final Class[] columnClass = new Class[]{Long.class,Double.class,LocalDate.class,String.class, Track.class, Long.class};

    public BillTableModel(List<Bill> bills) {
        this.bills = bills;
    }

    @Override
    public int getRowCount() {
        return bills.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Bill bill = bills.get(rowIndex);
        switch(columnIndex){
            case 0:
                return bill.getId();
            case 1:
                return bill.getTotalAmount();
            case 2:
                return bill.getDateOfPurchase();
            case 3:
                return bill.getDiscount() + "%";
            case 4:
                return bill.getTrack();
            case 5:
                return bill.getBuyer().getId();
            default:
                return null;
        }
    }
    
    public void addBill(Bill bill) {
        bills.add(bill);
        int lastIndex = bills.size()-1;
        fireTableRowsInserted(lastIndex, lastIndex);
    }
    
    @Override
    public String getColumnName(int column) {
        return columnNames[column]; 
    }

    public Bill getBill(int row) {
        return bills.get(row);
    }
    
    public void clear(){
        bills.clear();
        fireTableDataChanged();
    }
}
