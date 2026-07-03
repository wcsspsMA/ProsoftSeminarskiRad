/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.sql.SQLException;
import repository.Repository;
import repository.db.DbRepository;
import repository.db.impl.RepositoryDbGeneric;


/**
 *
 * @author Korisnik
 */
public abstract class AbstractSO {
    protected final Repository repository;
    
    public AbstractSO() {
        this.repository = new RepositoryDbGeneric();
    }
    
    public void execute(Object param) throws Exception {
        try {
            precondition(param);
            startTransaction();
            executeOperation(param);
            comitTransaction();
            System.out.println("Uspesno izvrsena operacija!!!");
        } catch (Exception exception) {
            exception.printStackTrace();
            rollbackTransaction();
            throw exception;
        }finally{
            disconnect();
        }
        
    }
    
    protected abstract void precondition(Object param)throws Exception;

    protected abstract void executeOperation(Object param) throws Exception;

    private void startTransaction() throws Exception {
        ((DbRepository) repository).connect();
    }

    protected void comitTransaction() throws Exception{
         ((DbRepository) repository).commit();
    }

    protected void rollbackTransaction() throws Exception {
        ((DbRepository) repository).rollback();
    }

    private void disconnect() throws Exception {
        ((DbRepository) repository).disconnect();
    }
}
