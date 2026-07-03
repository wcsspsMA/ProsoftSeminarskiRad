/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.bill;

import domain.Bill;
import domain.BillItem;
import domain.Employee;
import domain.GenericEntity;
import domain.Person;
import domain.TicketType;
import domain.Track;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class SearchBillSO extends AbstractSO{
    
    List<Bill> bills;
    
    @Override
    protected void precondition(Object param) throws Exception {
       if(param==null || !(param instanceof List)){
           throw new Exception("Prosledjeni argument nije validan!");
       }
       List<Object> args = (List<Object>) param;
       if(args.get(0)==null && args.get(1)==null && args.get(2)==null && args.get(3)==null){
           throw new Exception("Mora biti zadat barem jedan kriterijum pretrazivanja!");
       }
       
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        List<Object> args = (List<Object>) param;
        Employee emp = (Employee) args.get(0);
        Person buyer = (Person) args.get(1);
        TicketType tt = (TicketType) args.get(2);
        Track track = (Track) args.get(3);
        
        Bill searchingBill = new Bill();
        searchingBill.setBuyer(buyer);
        searchingBill.setEmployee(emp);
        searchingBill.setTrack(track);
        List<Bill> foundBills = (List<Bill>)repository.getAll(searchingBill);
        bills = new ArrayList<>();
        
        if(tt!=null){
            for(GenericEntity e : foundBills){
                Bill b = (Bill) e;
                BillItem searchingItem = new BillItem();
                searchingItem.setBill(b);
                searchingItem.setTicketType(tt);
                List<GenericEntity> foundItems = repository.getAll(searchingItem);
                if(!foundItems.isEmpty()){
                    BillItem bi = new BillItem();
                    bi.setBill(b);
                    List<BillItem> itemsOfBill = (List<BillItem>)repository.getAll(bi);
                    setTicketTypeForItem(itemsOfBill);
                    b.setBillItems(itemsOfBill);
                    bills.add(b);
                }
                
            }
        }
        else{
            for(GenericEntity e : foundBills){
                Bill b = (Bill) e;
                BillItem bi = new BillItem();
                bi.setBill(b);
                List<BillItem> itemsOfBill = (List<BillItem>)repository.getAll(bi);
                setTicketTypeForItem(itemsOfBill);
                b.setBillItems(itemsOfBill);
                bills.add(b);
            }
        }
    }

    public List<Bill> getBills() {
        return bills;
    }
    
    private void setTicketTypeForItem(List<BillItem> items) throws Exception{
        for (BillItem item : items) {
            if (item.getTicketType() != null && item.getTicketType().getId() != null) {
                TicketType fullTT = (TicketType) repository.getById(new TicketType(), item.getTicketType().getId());
                item.setTicketType(fullTT);
            }
        }
    }
    
}
