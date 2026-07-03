/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.employee;
import domain.*;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class LoginSO extends AbstractSO{
    Employee emp = null;
    
    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Employee)) {
            throw new Exception("Pogresan podatak je prosledjen!");
        }
        Employee emp = (Employee) param;
        String msg = "";
        if(emp.getUsername()==null || emp.getUsername().isEmpty()) msg+="Korisnicko ime ne moze biti prazno!\n";
        if(emp.getPassword()==null || emp.getPassword().isEmpty()) msg+="Korisnicka sifra ne moze biti prazna!\n";
        if(emp.getPassword().length()<7 || emp.getPassword().length()>14) msg+="Korisnicka sifra mora imati izmedju 6 i 15 karaktera!\n";
        if(!msg.isEmpty()){
            throw new Exception(msg);
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Employee e = (Employee) param;
        List<GenericEntity> list= repository.getAll(e);
        if(!list.isEmpty()){
            emp = (Employee) list.get(0);
        }
        else{
            throw new Exception("Korisnicko ime i sifra nisu ispravni!");
        }

    }

    public Employee getEmp() {
        return emp;
    }
    
    
}
