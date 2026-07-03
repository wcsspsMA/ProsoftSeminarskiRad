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
public class SearchPersonSO extends AbstractSO{
    
    List<Person> persons;

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof Person)){
            throw new Exception("Prosledjeni argument nije validan!");
        }
        Person searchingPerson = (Person) param;
        if (searchingPerson.getCat() == null
                && (searchingPerson.getFirstName() == null || searchingPerson.getFirstName().isEmpty())
                && (searchingPerson.getLastName() == null || searchingPerson.getLastName().isEmpty())
                && searchingPerson.getPhone() < 0) {
                throw new Exception("Barem jedan kriterijum pretrazivanja mora biti zadat!");
        }
        
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Person searchingPerson = (Person) param;
        List<GenericEntity> foundPersons = repository.getAll(searchingPerson);
        persons = new ArrayList<>();

        for(GenericEntity e : foundPersons){
            Person p = (Person) e;
            PersonCategory category = (PersonCategory)repository.getById(new PersonCategory(), p.getCat().getId());
            p.setCat(category);
            persons.add(p);
        }
        
            
    }

    public List<Person> getPersons() {
        return persons;
    }
    
    
    
}
