/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.bill;

import domain.Bill;
import domain.BillItem;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class UpdateBillSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof Bill)){
           throw new Exception("Prosledjeni parametar nije validan!");
        }
       
        Bill bill = (Bill) param;
        String message = "";
        if(bill.getEmployee() == null){
            message+="Zaposleni nije postavljen\n";
        }
        if(bill.getBuyer() == null){
            message +="Kupac nije postavljen!\n";
        }
        if(bill.getDateOfPurchase() == null){
            message +="Datum kupovine nije postavljen!\n";
        }
    
        if(bill.getBillItems() == null || bill.getBillItems().isEmpty()){
            message+="Racun mora imati bar jednu stavku!\n";
        }
        else{
            for(BillItem item : bill.getBillItems()){
                if(item.getTicketType() == null){
                    message+="Tip karte u stavkama nije postavljen!\n";
                }
                if(item.getQuantity() <= 0){
                    message+="Kolicina mora biti veca od 0!\n";
                }
            }
        }
        
        if(!message.isEmpty()) throw new Exception(message);
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Bill bill = (Bill) param;
        repository.edit(bill);
        List<BillItem> items = bill.getBillItems();
        for(BillItem item : items){
            item.setBill(bill);
            repository.add(item);
        }
    }
    
}
