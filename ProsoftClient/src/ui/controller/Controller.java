/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.controller;

import communication.*;
import domain.*;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public class Controller {
    private Employee currentEmployee;
    private static Controller instance;
    
    private Controller() throws Exception{}
    
    public static Controller getInstance() throws Exception{
        if(instance==null){
            instance=new Controller();
        }
        return instance;
    }

    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    public void setCurrentEmployee(Employee currentEmployee) {
        this.currentEmployee = currentEmployee;
    }
    
    public Employee login(Employee emp) throws Exception {
        Request request=new Request(Operation.LOGIN, emp);
        Response response = Communication.getInstance().login(request);
        if (response.getResponseType().equals(ResponseType.SUCCESS)){
             Employee employee= (Employee) response.getResult();
            return employee;
                //otvoriti glavnu formu...
        }else{
                 //JOptionPane.showMessageDialog(this, "Error in login: " + response.getException().getMessage());
                 throw response.getException();
        }
    }

    public List<PersonCategory> getAllCategories() throws Exception{
        Request request = new Request(Operation.GET_ALL_CATEGORIES,null);
        Response response = Communication.getInstance().getAllPersonCategories(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            List<PersonCategory> categories = (List) response.getResult();
            return categories;
        }
        else{
            throw response.getException();
        }
    }

    
    public List<TicketType> getAllTicketTypes() throws Exception{
        Request request = new Request(Operation.GET_ALL_TICKETTYPES,null);
        Response response = Communication.getInstance().getAllTicketTypes(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            List<TicketType> types = (List) response.getResult();
            return types;
        }
        else{
            throw response.getException();
        }
    }


    public List<Bill> getAllBillsByEmployee(Employee user) throws Exception{
        Request request = new Request(Operation.GET_ALL_BILLS,user);
        Response response = Communication.getInstance().getAllBills(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
             List<Bill> bills = (List) response.getResult();
             return bills;
        }
        else{
            throw response.getException();
        }
    }


    public void editBill(Bill changedBill) throws Exception{
        Request request = new Request(Operation.EDIT_BILL,changedBill);
        Response response = Communication.getInstance().editBill(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
             //nista ne vracam
        }
        else{
            throw response.getException();
        }
    }


    public List<Employee> getAllEmployees() throws Exception{
        Request request = new Request(Operation.GET_ALL_EMPLOYEES,null);
        Response response = Communication.getInstance().getAllEmployees(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
             List<Employee> employees = (List) response.getResult();
             return employees;
        }
        else{
            throw response.getException();
        }
    }

    public List<Person> getAllPersons() throws Exception{
        Request request = new Request(Operation.GET_ALL_PERSONS,null);
        Response response = Communication.getInstance().getAllPersons(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
             List<Person> persons = (List) response.getResult();
             return persons;
        }
        else{
            throw response.getException();
        }
    }

    public List<Bill> searchBills(List<Object> args) throws Exception{
        Request request = new Request(Operation.SEARCH_BILL,args);
        Response response = Communication.getInstance().searchBills(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
             List<Bill> bills = (List) response.getResult();
             return bills;
        }
        else{
            throw response.getException();
        }
    }

    public List<Person> searchPerson(Person p) throws Exception{
        Request request = new Request(Operation.SEARCH_PERSON,p);
        Response response = Communication.getInstance().searchPerson(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
             List<Person> persons = (List) response.getResult();
             return persons;
        }
        else{
            throw response.getException();
        }
    }

    public void deletePerson(Person p) throws Exception{
        Request request = new Request(Operation.DELETE_PERSON,p);
        Response response = Communication.getInstance().deletePerson(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            //ne vracam nista
        }
        else{
            throw response.getException();
        }
    }

    public void editPerson(Person p) throws Exception{
        Request request = new Request(Operation.EDIT_PERSON,p);
        Response response = Communication.getInstance().editPerson(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            //ne vracam nista
        }
        else{
            throw response.getException();
        }
    }

    public void addQualification(Qualification quali) throws Exception{
        Request request = new Request(Operation.ADD_QUALIFICATION,quali);
        Response response = Communication.getInstance().addQualification(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            //ne vracam nista
        }
        else{
            throw response.getException();
        }
    }

    public void updateBill(Bill bill) throws Exception{
        Request request = new Request(Operation.UPDATE_BILL,bill);
        Response response = Communication.getInstance().updateBill(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            //ne vracam nista, vrsim update
        }
        else{
            throw response.getException();
        }
    }

    public Long createBill() throws Exception{
        Request request = new Request(Operation.CREATE_BILL,null);
        Response response = Communication.getInstance().createBill(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            Long createdId = (Long)response.getResult();
            return createdId;
        }
        else{
            throw response.getException();
        }
    }

    public void deleteBill(Bill bill) throws Exception{
        Request request = new Request(Operation.DELETE_BILL,bill);
        Response response = Communication.getInstance().deleteBill(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }

    public Long createPerson() throws Exception{
        Request request = new Request(Operation.CREATE_PERSON,null);
        Response response = Communication.getInstance().createPerson(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            Long createdId = (Long)response.getResult();
            return createdId;
        }
        else{
            throw response.getException();
        }
    }

    public void updatePerson(Person person) throws Exception{
        Request request = new Request(Operation.UPDATE_PERSON,person);
        Response response = Communication.getInstance().updatePerson(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            //ne vracam nista, vrsim update
        }
        else{
            throw response.getException();
        }
    }

    
}
