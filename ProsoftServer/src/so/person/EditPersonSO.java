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
public class EditPersonSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof Person)){
            throw new Exception("Prosledjeni parametar nije validan!");
        }
        String msg = "";
        Person p = (Person) param;
        if(p.getId()==null) msg+="Identifikator osobe nije validan!\n";
        if(p.getFirstName()==null || p.getFirstName().isEmpty()) msg+="Ime osobe nije valdno!\n";
        if(p.getLastName()==null || p.getLastName().isEmpty()) msg+="Prezime osobe nije validno!\n";
        if(p.getCat()==null) msg+="Kategorija osobe nije validna!\n";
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
