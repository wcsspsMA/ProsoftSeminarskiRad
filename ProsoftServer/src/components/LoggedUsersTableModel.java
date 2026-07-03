/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package components;

import domain.Employee;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import threads.HandleClientThread;

/**
 *
 * @author Korisnik
 */
public class LoggedUsersTableModel extends AbstractTableModel{
    
    private List<HandleClientThread> onlineUsers;
    private final String[] columnNames = new String[]{"Ime","Prezime","Korisnicko Ime","Status"};
    private final Class[] columnClass = new Class[]{String.class,String.class,String.class,String.class};

    public LoggedUsersTableModel(List<HandleClientThread> onlineUsers) {
        this.onlineUsers = onlineUsers;
    }
    
    @Override
    public int getRowCount() {
       return onlineUsers.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        HandleClientThread user = onlineUsers.get(rowIndex);
        Employee emp = user.getEmployee();
        
        switch(columnIndex){
            case 0:
                return emp.getFirstName();
            case 1:
                return emp.getLastName();
            case 2:
                return emp.getUsername();
            case 3:
                return "ONLINE";
            default:
                return null;
        }
    }
    
    @Override
    public String getColumnName(int column) {
        return columnNames[column]; 
    }
    
}
