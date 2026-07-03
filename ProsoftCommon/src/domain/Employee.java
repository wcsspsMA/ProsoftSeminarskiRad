/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;


import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public class Employee implements GenericEntity{
    private Long id;
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private int phone;

    public Employee() {
    }

    public Employee(String firstName, String lastName, String username, String password, int phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return  firstName + " " + lastName;
    }

    @Override
    public String getTableName() {
        return "zaposleni";
    }

    @Override
    public String getColumnNamesForInsert() {
        return "firstName,lastName,username,password,phone";
    }

    @Override
    public String getInsertValues() {
        return firstName + "," +
                lastName + "," +
                username + "," +
                password + "," +
                phone;
    }

    @Override
    public List<GenericEntity> getList(ResultSet rs) {
       List<GenericEntity> list = new ArrayList<>();
       try{
           while(rs.next()){
               Long empId = rs.getLong("id");
               String empName = rs.getString("firstName");
               String empLastName = rs.getString("lastName");
               String uname = rs.getString("username");
               String passwd = rs.getString("password");
               int phoneNumber = rs.getInt("phone");
               Employee employee = new Employee(empName, empLastName, uname, passwd, phoneNumber);
               employee.setId(empId);
               list.add(employee);
           }
       }
       catch(Exception ex){
           ex.printStackTrace();
       }
       return list;
    }

    @Override
    public String getUpdateValues() {
        return null;
    }

    @Override
    public String getWhereContidition() {
        return null;
    }

    @Override
    public String getSearchCondition() {
        StringBuilder sb = new StringBuilder();
        sb.append("1=1");
        if(username!=null && !username.isEmpty()) sb.append(" AND username = '").append(username).append("'");
        if(password!=null && !password.isEmpty()) sb.append(" AND password = '").append(password).append("'");
        return sb.toString();
    }

    
}
