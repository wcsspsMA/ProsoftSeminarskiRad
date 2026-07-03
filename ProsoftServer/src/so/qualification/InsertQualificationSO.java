/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.qualification;

import domain.Qualification;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class InsertQualificationSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof Qualification)){
            throw new Exception("Prosledjeni argument nije validan!");
        }
        Qualification quali = (Qualification) param;
        String msg = "";
        if(quali.getTitle().isEmpty() || quali.getTitle().isEmpty()) msg+="Naziv strucne spreme nije validan!\n";
        if(quali.getDescription().isEmpty() || quali.getDescription()==null) msg+="Opis strucne spreme nije validan!\n";
        if(quali.getDescription().length()>255) msg+="Opis strucne spreme ne moze imati vise od 255 karaktera!\n";
        if(!msg.isEmpty()){
            throw new Exception(msg);
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
       Qualification q = (Qualification) param;
       repository.add(q);
    }
    
}
