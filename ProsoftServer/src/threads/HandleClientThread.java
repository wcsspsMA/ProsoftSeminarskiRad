/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;
import domain.*;
import java.net.Socket;
import communication.*;
import java.io.IOException;
import java.util.List;
import logic.Controller;

/**
 *
 * @author Korisnik
 */
public class HandleClientThread extends Thread{
    private Socket socket;
    private ServerThread server;
    private Employee employee;
    private Sender sender;
    private Receiver receiver;
    
    public HandleClientThread(Socket socket,ServerThread server) throws IOException {
        this.socket = socket;
        this.server = server;
        sender = new Sender(socket);
        receiver = new Receiver(socket);
    }

    public Employee getEmployee() {
        return employee;
    }
    
    @Override
    public void run(){
        try{
            while (!socket.isClosed()) {
            
                Request request = (Request) receiver.receive();
                Response response = handleRequest(request);
                sender.send(response);
            }
        }catch(Exception ex){
            System.out.println("Korisnik se odjavio!");
        }
        finally{
            try{
                socket.close();
            }
            catch(Exception e) {
                e.printStackTrace();
            }
            server.removeClient(this);
        }
            
    }
    

    private Response handleRequest(Request request) {
       switch(request.getOperation()){
           case LOGIN:
               return login(request);
           case GET_ALL_CATEGORIES:
               return getAllCategories(request);
           case GET_ALL_PERSONS:
               return getAllPersons(request);
           case GET_ALL_TICKETTYPES:
               return getAllTicketTypes(request);
           case EDIT_BILL:
               return editBill(request);
           case GET_ALL_EMPLOYEES:
               return GetAllEmployees();
           case SEARCH_BILL:
               return searchBills(request);
           case SEARCH_PERSON:
               return searchPerson(request);
           case DELETE_PERSON:
               return deletePerson(request);
           case EDIT_PERSON:
               return editPerson(request);
           case ADD_QUALIFICATION:
               return addQualification(request);
           case CREATE_BILL:
               return createBill(request);
           case UPDATE_BILL:
               return updateBill(request);
           case DELETE_BILL:
               return deleteBill(request);
           case CREATE_PERSON:
               return createPerson(request);
           case UPDATE_PERSON:
               return updatePerson(request);
       }
       return null;
    }
    
    public Socket getSocket() {
        return socket;
    }
    
    private Response login(Request request){
        Response response = new Response();
        Employee requestEmp = (Employee) request.getArgument();
        try{
            if (server.isEmployeeLoggedIn(requestEmp)) {
                throw new Exception("Korisnik je vec prijavljen na sistem!");
            }
            Employee emp = Controller.getInstance().login(requestEmp);
            System.out.println("Uspesna prijava na sistem!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(emp);
            this.employee = emp;
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;    
    }

    private Response getAllCategories(Request request) {
        Response response = new Response();
        try{
            List<PersonCategory> categories = Controller.getInstance().getAllCategories();
            System.out.println("Uspesno ucitana lista kategorija osoba!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(categories);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response getAllPersons(Request request) {
        Response response = new Response();
        try{
            List<Person> persons= Controller.getInstance().getAllPersons();
            System.out.println("Uspseno ucitavanje liste osoba!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(persons);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response getAllTicketTypes(Request request) {
        Response response = new Response();
        try{
            List<TicketType> types = Controller.getInstance().getAllTicketTypes();
            System.out.println("Uspseno ucitavanje liste tipova karata!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(types);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }




    private Response editBill(Request request) {
        Response response = new Response();
        Bill bill = (Bill) request.getArgument();
        try{
            Controller.getInstance().editBill(bill);
            System.out.println("Uspesna izmena racuna!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }


    private Response GetAllEmployees() {
        Response response = new Response();
        try{
            List<Employee> employees = Controller.getInstance().getAllEmployes();
            System.out.println("Uspesno ucitavanje liste zaposlenih!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(employees);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response searchBills(Request request) {
        Response response = new Response();
        List<Object> args = (List)request.getArgument();
        try{
            List<Bill> bills = Controller.getInstance().searchBills(args);
            System.out.println("Uspesna pretraga racuna!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(bills);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response searchPerson(Request request) {
        Response response = new Response();
        Person searchingPerson = (Person) request.getArgument();
        try{
            List<Person> persons = Controller.getInstance().searchPerson(searchingPerson);
            System.out.println("Uspesna pretraga osboba");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(persons);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response deletePerson(Request request) {
        Response response = new Response();
        Person p = (Person) request.getArgument();
        try{
            Controller.getInstance().deletePerson(p);
            System.out.println("Uspesno brisanje osobe");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response editPerson(Request request) {
        Response response = new Response();
        Person p = (Person) request.getArgument();
        try{
            Controller.getInstance().editPerson(p);
            System.out.println("Uspesna izmena osobe");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response addQualification(Request request) {
        Response response = new Response();
        Qualification q = (Qualification) request.getArgument();
        try{
            Controller.getInstance().addQualification(q);
            System.out.println("Uspesno ubacivanje strucne spreme");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response createBill(Request request) {
        Response response = new Response();
        try{
            Long createdId = Controller.getInstance().createBill();
            System.out.println("Uspesno kreiranje racuna!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(createdId);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response updateBill(Request request) {
        Response response = new Response();
        Bill bill = (Bill) request.getArgument();
        try{
            Controller.getInstance().updateBill(bill);
            System.out.println("Uspesno pamcenje racuna");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response deleteBill(Request request) {
        Response response = new Response();
        Bill bill = (Bill) request.getArgument();
        try{
            Controller.getInstance().deleteBill(bill);
            System.out.println("Uspesno brisanje racuna");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response createPerson(Request request){
        Response response = new Response();
        try{
            Long createdId = Controller.getInstance().createPerson();
            System.out.println("Uspesno kreiranje osobe!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(createdId);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response updatePerson(Request request){
        Response response = new Response();
        Person person = (Person) request.getArgument();
        try{
            Controller.getInstance().updatePerson(person);
            System.out.println("Uspesno pamcenje osobe");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        }
        catch(Exception ex){
            ex.printStackTrace();
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

}
