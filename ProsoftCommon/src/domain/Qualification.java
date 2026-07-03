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
public class Qualification implements GenericEntity{
    private Long id;
    private String title;
    private String description;

    public Qualification() {
    }

    public Qualification(String title, String description) {
        this.title = title;
        this.description = description;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return title;
    }

    @Override
    public String getTableName() {
        return "strsprema";
    }

    @Override
    public String getColumnNamesForInsert() {
        return "title,description";
    }

    @Override
    public String getInsertValues() {
        return "'" + title + "','" + description + "'";
    }

    @Override
    public List<GenericEntity> getList(ResultSet rs) {
        List<GenericEntity> list = new ArrayList<>();
        try{
            while(rs.next()){
                Long qId = rs.getLong("id");
                String qName = rs.getString("title");
                String desc = rs.getString("description");
                Qualification q = new Qualification(qName, desc);
                q.setId(qId);
                list.add(q);
            }
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
        return list;
    }

    @Override
    public String getUpdateValues() {
        return "title = '"+title+"', description = '" + description + "'";
    }

    @Override
    public String getWhereContidition() {
       return "id = " + id;
    }

    @Override
    public String getSearchCondition() {
        return "1=1";
    }

    
}
