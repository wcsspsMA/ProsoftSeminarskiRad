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
public class DeletePersonSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof Person)){
            throw new Exception("Prosledjeni argument nije validan!");
        }
        Person p = (Person) param;
        if(p.getId()==null){
            throw new Exception("Identifikator osobe nije validan!");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Person p = (Person) param;
        repository.delete(p);
    }
    
}
