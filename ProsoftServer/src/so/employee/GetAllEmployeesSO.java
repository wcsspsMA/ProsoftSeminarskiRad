/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.employee;

import domain.Employee;
import domain.GenericEntity;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class GetAllEmployeesSO extends AbstractSO{
    
    List<Employee> employees;

    @Override
    protected void precondition(Object param) throws Exception {
        //nema preduslova
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        List<Employee> list = repository.getAll(new Employee());
        
        employees = new ArrayList<>();

        for (GenericEntity e : list) {
            employees.add((Employee) e);
        }
    }

    public List<Employee> getEmployees() {
        return employees;
    }
    
}
