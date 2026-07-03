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
public class Person implements GenericEntity{
    private Long id;
    private String firstName;
    private String lastName;
    private int phone;
    private PersonCategory cat;

    public Person() {
    }

    public Person(String firstName, String lastName, int phone, PersonCategory cat) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.cat = cat;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public PersonCategory getCat() {
        return cat;
    }

    public void setCat(PersonCategory cat) {
        this.cat = cat;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " " + phone;
    }

    @Override
    public String getTableName() {
        return "osoba";
    }

    @Override
    public String getColumnNamesForInsert() {
        return "firstName,lastName,phone,category";
    }

    @Override
    public String getInsertValues() {
        if(firstName==null && lastName==null && cat==null){
            return "null,null,null,null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("'").append(firstName).append("'").append(",")
                .append("'").append(lastName).append("'").append(",")
                .append(phone).append(",")
                .append(cat.getId());
        return sb.toString();
    }

    @Override
    public List<GenericEntity> getList(ResultSet rs) {
        List<GenericEntity> list = new ArrayList<>();
        try{
            while(rs.next()){
                Long personId = rs.getLong("id");
                String pName = rs.getString("firstName");
                String pLastName = rs.getString("lastName");
                int phoneNumber = rs.getInt("phone");
                PersonCategory pcat = new PersonCategory();
                Long pcatId = rs.getLong("category");
                pcat.setId(pcatId);
                Person p = new Person(pName, pLastName, phoneNumber, pcat);
                p.setId(personId);;
                list.add(p);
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
        sb.append("firstName = '").append(firstName)
                .append("', lastName = '").append(lastName)
                .append("', phone = ").append(phone)
                .append(", category = ").append(cat.getId());
        return sb.toString();
    }

    @Override
    public String getWhereContidition() {
        return "id = " + id;
    }

    @Override
    public String getSearchCondition() {
        StringBuilder sb = new StringBuilder();
        sb.append("1=1");
        if(firstName!=null && !firstName.isEmpty()) sb.append(" AND firstName = '").append(firstName).append("'");
        if(lastName!=null && !lastName.isEmpty()) sb.append(" AND lastName = '").append(lastName).append("'");
        if(phone>0) sb.append(" AND phone = ").append(phone);
        if(cat!=null) sb.append(" AND category = ").append(cat.getId());
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person p = (Person) obj;
        return this.getId().equals(p.getId());
    }
}
