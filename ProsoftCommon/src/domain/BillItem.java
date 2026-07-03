/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public class BillItem implements GenericEntity{
    private Bill bill;
    private Long rb;
    private int quantity;
    private double price;
    private double amount;
    private Sector sector;
    private TicketType ticketType;
    
    private boolean isEdited = false;

    public BillItem() {
    }

    public BillItem(int quantity, double price, double amount, Sector sector, TicketType ticketType) {
        this.quantity = quantity;
        this.price = price;
        this.amount = amount;
        this.sector = sector;
        this.ticketType = ticketType;
    }

    public boolean getIsEdited() {
        return isEdited;
    }

    public void setIsEdited(boolean isEdited) {
        this.isEdited = isEdited;
    }
    
    
    public Long getRb() {
        return rb;
    }

    public void setRb(Long rb) {
        this.rb = rb;
    }

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public TicketType getTicketType() {
        return ticketType;
    }

    public void setTicketType(TicketType ticketType) {
        this.ticketType = ticketType;
    }

    @Override
    public String getTableName() {
        return "stavkaracuna";
    }

    @Override
    public String getColumnNamesForInsert() {
        return "idRacun,rb,quantity,price,amount,ticketType,sector";
    }

    @Override
    public String getInsertValues() {
        return bill.getId() + ",'" +
           rb + "'," +
           quantity + ",'" +
           price + "'," +
           amount + "," +
           ticketType.getId() + ",'" +
           sector.toString() + "'";
    }

    @Override
    public void setId(Long id) {
        //
    }

    @Override
    public Long getId() {
        return bill.getId();
    }

    @Override
    public List<GenericEntity> getList(ResultSet rs) {
        List<GenericEntity> list = new ArrayList<>();
        try{
            while(rs.next()){
                Long idBill = rs.getLong("idRacun");
                Long redBr = rs.getLong("rb");
                int quant = rs.getInt("quantity");
                double itemPrice = rs.getDouble("price");
                double itemAmount = rs.getDouble("amount");
                Long idTicketType = rs.getLong("ticketType");
                Sector sec = Sector.valueOf(rs.getString("sector"));
                Bill mainBill = new Bill();
                mainBill.setId(idBill);
                TicketType tt = new TicketType();
                tt.setId(idTicketType);
                BillItem bi = new  BillItem(quant, itemPrice, itemAmount, sec, tt);
                bi.setBill(mainBill);
                bi.setRb(redBr);
                list.add(bi);
            }
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
        return list;
    }

    @Override
    public String getUpdateValues() {
        StringBuilder sb = new StringBuilder();
        sb.append("quantity = ").append(quantity)
                .append(", price = ").append(price)
                .append(", amount = ").append(amount)
                .append(", ticketType = ").append(ticketType.getId())
                .append(", sector = '").append(sector.toString()).append("'");
        return sb.toString();
    }

    @Override
    public String getWhereContidition() {
        StringBuilder sb = new StringBuilder();
        sb.append("idRacun = ").append(bill.getId()).append(" AND rb = ").append(rb);
        return sb.toString();
    }

    @Override
    public String getSearchCondition() {
        StringBuilder sb = new StringBuilder();
        sb.append("1=1");
        if(bill!=null) sb.append(" AND idRacun = ").append(bill.getId());
        if(ticketType!=null) sb.append(" AND ticketType = ").append(ticketType.getId());
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BillItem other = (BillItem) obj;
        return this.amount == other.amount
            && this.price == other.price
            && this.quantity == other.quantity
            && this.sector.equals(other.sector)
            && this.ticketType.getId().equals(other.ticketType.getId());
    }
}
