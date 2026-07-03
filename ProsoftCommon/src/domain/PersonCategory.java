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
public class PersonCategory implements GenericEntity{
    private Long id;
    private String title;
    private String description;

    public PersonCategory() {
    }

    public PersonCategory(String title, String description) {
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
        return "kategorijaosobe";
    }

    @Override
    public String getColumnNamesForInsert() {
        return "title,description";
    }

    @Override
    public String getInsertValues() {
        return "'" + title + "','" +
                description + "'";
    }

    @Override
    public List<GenericEntity> getList(ResultSet rs) {
        List<GenericEntity> list = new ArrayList<>();
        try{
            while(rs.next()){
                Long catId = rs.getLong("id");
                String name = rs.getString("title");
                String desc = rs.getString("description");
                PersonCategory cat = new PersonCategory(name, desc);
                cat.setId(catId);
                list.add(cat);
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
        sb.append("title = '").append(title)
                .append("', description = '").append(description).append("'");
        return sb.toString();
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
