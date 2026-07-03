/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.personcategory;

import domain.GenericEntity;
import domain.PersonCategory;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class GetAllCategoriesSO extends AbstractSO{
    
    private List<PersonCategory> listOfCategories;

    @Override
    protected void precondition(Object param) throws Exception {
       //
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        List<GenericEntity> list = repository.getAll(new PersonCategory());

        listOfCategories = new ArrayList<>();

        for (GenericEntity e : list) {
            listOfCategories.add((PersonCategory) e);
        }
    }

    public List<PersonCategory> getListOfCategories() {
        return listOfCategories;
    }
    
    
    
}
