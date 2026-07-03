/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.tickettype;

import domain.GenericEntity;
import domain.PersonCategory;
import domain.TicketType;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class GetAllTicketTypesSO extends AbstractSO{
    
    private List<TicketType> ticketTypes;

    @Override
    protected void precondition(Object param) throws Exception {
        
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        List<GenericEntity> list = repository.getAll(new TicketType());
        
        ticketTypes = new ArrayList<>();

        for (GenericEntity e : list) {
            ticketTypes.add((TicketType) e);
        }
    }

    public List<TicketType> getTicketTypes() {
        return ticketTypes;
    }
    
}
