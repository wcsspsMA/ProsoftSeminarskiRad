/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.Date;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public class Bill implements GenericEntity{
    private Long id;
    private double totalAmount;
    private LocalDate dateOfPurchase;
    private double discount;
    private Track track;
    private Employee employee;
    private Person buyer;
    private List<BillItem> billItems;
    
    

    public Bill() {
    }

    public Bill(double totalAmount, LocalDate dateOfPurchase, double discount, Track track, Employee employee,Person buyer) {
        this.totalAmount = totalAmount;
        this.dateOfPurchase = dateOfPurchase;
        this.discount = discount;
        this.track = track;
        this.employee = employee;
        this.buyer = buyer;
    }
    
    
    public Bill(double totalAmount, LocalDate dateOfPurchase, double discount, Track track) {
        this.totalAmount = totalAmount;
        this.dateOfPurchase = dateOfPurchase;
        this.discount = discount;
        this.track = track;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDate getDateOfPurchase() {
        return dateOfPurchase;
    }

    public void setDateOfPurchase(LocalDate dateOfPurchase) {
        this.dateOfPurchase = dateOfPurchase;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public Track getTrack() {
        return track;
    }

    public void setTrack(Track track) {
        this.track = track;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Person getBuyer() {
        return buyer;
    }

    public void setBuyer(Person buyer) {
        this.buyer = buyer;
    }

    @Override
    public String getTableName() {
        return "racun";
    }

    @Override
    public String getColumnNamesForInsert() {
       return "totalAmount,purchaseDate,discount,track,employee,person";
    }

    @Override
    public String getInsertValues() {
        if (dateOfPurchase == null && employee == null && buyer == null) {
            return "null, null, null, null, null, null";
        }
        return totalAmount + ",'" +
           Date.valueOf(dateOfPurchase) + "'," +
           discount + ",'" +
           track.toString() + "'," +
           employee.getId() + "," +
           buyer.getId();
    }

    @Override
    public List<GenericEntity> getList(ResultSet rs){
        List<GenericEntity> list = new ArrayList<>();
        try{
            while(rs.next()){
                Long idBill = rs.getLong("id");
                double totalAmo = rs.getDouble("totalAmount");
                LocalDate purchaseDate = rs.getDate("purchaseDate").toLocalDate();
                double disc = rs.getDouble("discount");
                Track trackLocation = Track.valueOf(rs.getString("track"));
                Long empId = rs.getLong("employee");
                Long buyerId = rs.getLong("person");
                Employee emp = new Employee();
                emp.setId(empId);
                Person p = new Person();
                p.setId(buyerId);
                Bill b = new Bill(totalAmo,purchaseDate,disc,trackLocation,emp,p);
                b.setId(idBill);
                list.add(b); 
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
        sb.append("totalAmount = ").append(totalAmount).append(", ")
            .append("purchaseDate ='").append(Date.valueOf(dateOfPurchase)).append("',")
            .append("discount = ").append(discount).append(",")
            .append("track = '").append(track.name()).append("', ")
            .append("employee = ").append(employee.getId()).append(",")
            .append("person = ").append(buyer.getId());
        return sb.toString();
    }

    @Override
    public String getWhereContidition() {
        StringBuilder sb = new StringBuilder();
        sb.append("id = ").append(id);
        return sb.toString();
    }

    public List<BillItem> getBillItems() {
        return billItems;
    }

    public void setBillItems(List<BillItem> billItems) {
        this.billItems = billItems;
    }

    @Override
    public String getSearchCondition() {
        StringBuilder sb = new StringBuilder();
        sb.append("1=1");
        if(employee!=null) sb.append(" AND employee = ").append(employee.getId());
        if(buyer!=null) sb.append(" AND person = ").append(buyer.getId());
        if(track!=null) sb.append(" AND track = '").append(track).append("'");
        
        return sb.toString();
    }
    
    
    
}
