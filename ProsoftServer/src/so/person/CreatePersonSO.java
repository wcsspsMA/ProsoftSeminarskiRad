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
public class CreatePersonSO extends AbstractSO{
    
    Long createdId;

    @Override
    protected void precondition(Object param) throws Exception {
        //nema uslova, jer samo zauzimam red u bazi
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        createdId = repository.add(new Person());
    }

    public Long getCreatedId() {
        return createdId;
    }
    
    
}
