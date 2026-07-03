/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.component;

import domain.Person;
import domain.PersonCategory;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Korisnik
 */
public class PersonTableModel extends AbstractTableModel{
    
    private List<Person> persons;
    private final String[] columnNames = new String[]{"ID","Ime","Prezime","Telefon", "Kategorija"};
    private final Class[] columnClass = new Class[]{Long.class,String.class,String.class,Integer.class, PersonCategory.class};

    public PersonTableModel(List<Person> persons) {
        this.persons = persons;
    }
    
    
    
    @Override
    public int getRowCount() {
        return persons.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Person p = persons.get(rowIndex);
        switch(columnIndex){
            case 0:
                return p.getId();
            case 1:
                return p.getFirstName();
            case 2:
                return p.getLastName();
            case 3:
                return p.getPhone();
            case 4:
                return p.getCat();
            default:
                return null;
        }
    }
    
    public void addPerson(Person p) {
        persons.add(p);
        int lastIndex = persons.size()-1;
        fireTableRowsInserted(lastIndex, lastIndex);
    }
    
    @Override
    public String getColumnName(int column) {
        return columnNames[column]; 
    }

    public Person getPerson(int row) {
        return persons.get(row);
    }
    
    public void clear(){
        persons.clear();
        fireTableDataChanged();
    }
    
}
