/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.Date;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public class EmployeeQualification implements GenericEntity{
    private Employee employee;
    private Qualification qualification;
    private LocalDate date;

    public EmployeeQualification() {
    }

    public EmployeeQualification(Employee employee, Qualification qualification, LocalDate date) {
        this.employee = employee;
        this.qualification = qualification;
        this.date = date;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Qualification getQualification() {
        return qualification;
    }

    public void setQualification(Qualification qualification) {
        this.qualification = qualification;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String getTableName() {
        return "zass";
    }

    @Override
    public String getColumnNamesForInsert() {
        return "employee,educationLevel,fromDate";
    }

    @Override
    public String getInsertValues() {
        return employee.getId() + "," +
                qualification.getId() + "," +
                Date.valueOf(date);
    }

    @Override
    public void setId(Long id) {
        //
    }

    @Override
    public Long getId() {
       return null;
    }

    @Override
    public List<GenericEntity> getList(ResultSet rs) {
        List<GenericEntity> list = new ArrayList<>();
        try{
            while(rs.next()){
                Long empId = rs.getLong("employee");
                Long qualiId = rs.getLong("educationLevel");
                LocalDate dateFrom = rs.getDate("fromDate").toLocalDate();
                Employee emp = new Employee();
                emp.setId(empId);
                Qualification q = new Qualification();
                q.setId(qualiId);
                EmployeeQualification eq = new EmployeeQualification(emp, q, dateFrom);
                list.add(eq);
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
        return "1=1";
    }

    
}
