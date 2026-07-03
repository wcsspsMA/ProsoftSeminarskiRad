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
public class TicketType implements GenericEntity{
    private Long id;
    private String title;
    private String duration;
    private String description;
    private double price;

    public TicketType() {
    }

    public TicketType(String title, String duration, String description, double price) {
        this.title = title;
        this.duration = duration;
        this.description = description;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return title + " " + duration;
    }

    @Override
    public String getTableName() {
        return "tipkarte";
    }

    @Override
    public String getColumnNamesForInsert() {
        return "name,length,description,price";
    }

    @Override
    public String getInsertValues() {
        return "'" + title + "','" +
                duration + "','" +
                description + "'," +
                price;
    }

    @Override
    public List<GenericEntity> getList(ResultSet rs) {
        List<GenericEntity> list = new ArrayList<>();
        try{
            while(rs.next()){
                Long ttId = rs.getLong("id");
                String ttTitle = rs.getString("name");
                String ttDuration = rs.getString("length");
                String ttDescription = rs.getString("description");
                double ttPrice = rs.getDouble("price");
                TicketType tt = new TicketType(ttTitle, ttDuration, ttDescription, ttPrice);
                tt.setId(ttId);
                list.add(tt);
            }
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
        return list;
    }

    @Override
    public String getUpdateValues() {
        return null;
    }

    @Override
    public String getWhereContidition() {
        return null;
    }

    @Override
    public String getSearchCondition() {
        return "1=1";
    }

    
}
