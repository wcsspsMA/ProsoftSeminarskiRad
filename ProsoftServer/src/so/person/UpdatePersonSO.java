/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.person;

import domain.Person;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class UpdatePersonSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Person)) {
            throw new Exception("Pogresan podatak je prosledjen");
        }
        Person p = (Person) param;
        String msg = "";
        if(p.getFirstName()==null || p.getFirstName().isEmpty()) msg+="Ime osobe ne moze biti prazno!\n";
        if(p.getLastName()==null || p.getLastName().isEmpty()) msg+="Prezime osobe ne moze biti prazno!\n";
        if(p.getCat()==null) msg+="Kategorija osobe nije zadata!\n";
        if(p.getPhone() <= 0 || String.valueOf(p.getPhone()).length() != 9) msg += "Broj telefona nije validan!\n";
        if(!msg.isEmpty()){
            throw new Exception(msg);
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Person p = (Person) param;
        repository.edit(p);
    }
    
}
