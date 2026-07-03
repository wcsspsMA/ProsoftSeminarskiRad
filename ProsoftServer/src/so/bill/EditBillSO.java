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
public class EditBillSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
       if(param==null || !(param instanceof Bill)){
           throw new Exception("Prosledjeni argument nije validan!");
       }
       
       Bill billToEdit = (Bill) param;
       String msg = "";
       if(billToEdit.getBuyer()==null) msg+="Kupac nije validan!\n";
       if(billToEdit.getEmployee()==null) msg+="Zaposleni nije validan!\n";
       if(billToEdit.getBillItems() == null || billToEdit.getBillItems().size()==0) msg+="Racun mora imati barem jednu stavku!\n";
       if(billToEdit.getDateOfPurchase()==null) msg+="Datum kupovine nije validan!\n";
       if(billToEdit.getTrack()==null) msg+="Trka nije validna!\n";
       if(billToEdit.getDiscount()<0) msg+="Vrednost popusta nije validan!\n";
       if(billToEdit.getTotalAmount()<0) msg+="Vrednost ukupnog iznosa nije validna!\n";
       if(!msg.isEmpty()){
           throw new Exception(msg);
       }
       
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Bill bill = (Bill) param;
        BillItem searchingItem = new BillItem();
        searchingItem.setBill(bill);
        List<BillItem> oldItems = repository.getAll(searchingItem);
        List<BillItem> newItems = bill.getBillItems();
        
        repository.edit(bill);  
        
        for (BillItem newItem : newItems){
            if(newItem.getIsEdited()) repository.edit(newItem);
        }
        
        for (BillItem oldItem : oldItems) {
            boolean found = false;
            for (BillItem newItem : newItems) {
                if (oldItem.equals(newItem)) {
                    
                    found = true;
                    break;
                }
            }
            if (!found) {
                repository.delete(oldItem);
            }
        }
        
        for (BillItem newItem : newItems){
            boolean found = false;
            for(BillItem oldItem : oldItems){
                if(newItem.equals(oldItem)){
                    found = true;
                    break;
                }
            }
            if(!found){
                repository.add(newItem);
            }
        }
        
    }
    
}
