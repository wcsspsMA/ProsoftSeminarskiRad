/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.bill;

import domain.Bill;
import domain.BillItem;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class DeleteBillSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof Bill)){
            throw new Exception("Prosledjeni argument nije validan");
        }
        Bill bill = (Bill) param;
        if(bill.getId()==null) throw new Exception("Identifikator racuna nije zadat");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Bill billToDelete = (Bill) param;
        repository.delete(billToDelete);
    }
    
}
