/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public interface GenericEntity extends Serializable{
    String getTableName();
    String getColumnNamesForInsert();
    String getInsertValues();
    void setId(Long id);
    Long getId();
    public List<GenericEntity> getList(ResultSet rs);
    String getUpdateValues();
    String getWhereContidition();
    String getSearchCondition();
}
