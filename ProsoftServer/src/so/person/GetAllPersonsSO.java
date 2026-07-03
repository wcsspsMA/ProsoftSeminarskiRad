/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.person;

import domain.GenericEntity;
import domain.Person;
import domain.PersonCategory;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class GetAllPersonsSO extends AbstractSO{
    
    private List<Person> persons;

    @Override
    protected void precondition(Object param) throws Exception {
       //
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        List<GenericEntity> list = repository.getAll(new Person());
        
        persons = new ArrayList<>();

        for (GenericEntity e : list) {
            Person p = (Person) e;
            PersonCategory cat = (PersonCategory) repository.getById(new PersonCategory(), p.getCat().getId());
            p.setCat(cat);
            persons.add(p);
        }
    }

    public List<Person> getPersons() {
        return persons;
    }
    
}
