/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.impl;

import domain.GenericEntity;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import repository.db.DbConnectionFactory;
import repository.db.DbRepository;

/**
 *
 * @author Korisnik
 */
public class RepositoryDbGeneric implements DbRepository<GenericEntity, Long>{
    
    @Override
    public List<GenericEntity> getAll(GenericEntity entity) throws Exception {
        try{
            Connection connection = DbConnectionFactory.getInstance().getConnection();
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM ")
                    .append(entity.getTableName())
                    .append(" WHERE ")
                    .append(entity.getSearchCondition());
            String query = sb.toString();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            List<GenericEntity> list = entity.getList(rs);
            rs.close();
            statement.close();
            return list;
        }
        catch(Exception ex){
            ex.printStackTrace();
            throw ex;
        }
    }
    
    @Override
    public Long add(GenericEntity entity) throws Exception {
        try {
            Connection connection = DbConnectionFactory.getInstance().getConnection();
            StringBuilder sb = new StringBuilder();
            sb.append("INSERT INTO ")
                    .append(entity.getTableName())
                    .append("(").append(entity.getColumnNamesForInsert()).append(")")
                    .append(" VALUES (").append(entity.getInsertValues()).append(")");
            String query = sb.toString();
            System.out.println(query);
            Statement statement = connection.createStatement();
            statement.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);
            ResultSet rsKey = statement.getGeneratedKeys();
            Long id = null;
            if (rsKey.next()) {
                id = rsKey.getLong(1);
                entity.setId(id);
            }
            statement.close();
            rsKey.close();
            return id;
        } catch (SQLException ex) {
            ex.printStackTrace();
            throw ex;
        }
    }
    
    @Override
    public void edit(GenericEntity entity) throws Exception {
        try{
            Connection connection = DbConnectionFactory.getInstance().getConnection();
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE ")
                    .append(entity.getTableName())
                    .append(" SET ")
                    .append(entity.getUpdateValues())
                    .append(" WHERE ")
                    .append(entity.getWhereContidition());
            
            String query = sb.toString();
            System.out.println(query);
            Statement statement = connection.createStatement();
            statement.executeUpdate(query);
            statement.close();
        }
        catch(Exception ex){
            ex.printStackTrace();
            throw ex;
        }
    }

    @Override
    public void delete(GenericEntity entity) throws Exception {
        try {
            Connection connection = DbConnectionFactory.getInstance().getConnection();

            StringBuilder sb = new StringBuilder();
            sb.append("DELETE FROM ")
                .append(entity.getTableName())
                .append(" WHERE ")
                .append(entity.getWhereContidition());

            String query = sb.toString();
            System.out.println(query);

            Statement statement = connection.createStatement();
            statement.executeUpdate(query);

            statement.close();

        } 
        catch (SQLException ex) {
            ex.printStackTrace();
            throw ex;
        }
    }

    @Override
    public GenericEntity getById(GenericEntity entity, Long k) throws Exception {
        try {
            Connection connection = DbConnectionFactory.getInstance().getConnection();

            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM ")
                .append(entity.getTableName())
                .append(" WHERE id = ")
                .append(k);

            String query = sb.toString();
            System.out.println(query);

            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            List<GenericEntity> list = entity.getList(rs);
            rs.close();
            statement.close();
            if(!list.isEmpty()) return list.get(0);
            return null;
        } 
        catch (SQLException ex) {
            ex.printStackTrace();
            throw ex;
        }
    }
}
