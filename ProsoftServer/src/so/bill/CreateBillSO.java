/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.bill;

import domain.Bill;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class CreateBillSO extends AbstractSO{
    
    Long createdId;

    @Override
    protected void precondition(Object param) throws Exception {
        //nema preduslova za rezervisanje reda u bazi;
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        createdId = repository.add(new Bill());
    }

    public Long getCreatedId() {
        return createdId;
    }
    
    
}
