/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;
import domain.*;
import java.util.List;
import repository.db.DbRepository;
import repository.db.impl.RepositoryDbGeneric;
import so.bill.CreateBillSO;
import so.bill.DeleteBillSO;
import so.bill.EditBillSO;
import so.bill.SearchBillSO;
import so.bill.UpdateBillSO;
import so.employee.GetAllEmployeesSO;
import so.employee.LoginSO;
import so.person.CreatePersonSO;
import so.person.DeletePersonSO;
import so.person.EditPersonSO;
import so.person.GetAllPersonsSO;
import so.person.SearchPersonSO;
import so.person.UpdatePersonSO;
import so.personcategory.GetAllCategoriesSO;
import so.qualification.InsertQualificationSO;
import so.tickettype.GetAllTicketTypesSO;

/**
 *
 * @author Korisnik
 */
public class Controller {
    private static Controller instance;
    private Employee currentEmployee;
    private final DbRepository dbGeneric;
    
    private Controller(){
        this.dbGeneric = new RepositoryDbGeneric();
    }
    
    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }
    
    public Employee login(Employee employee) throws Exception {
        LoginSO loginSO = new LoginSO();
        loginSO.execute(employee);
        return loginSO.getEmp();
    }

    public List<PersonCategory> getAllCategories() throws Exception{
        GetAllCategoriesSO so = new GetAllCategoriesSO();
        so.execute(null);
        System.out.println("Punim preko sistemske!");
        return so.getListOfCategories();
    }

    public List<TicketType> getAllTicketTypes() throws Exception{
        GetAllTicketTypesSO so = new GetAllTicketTypesSO();
        so.execute(null);
        return so.getTicketTypes();
    }



    public void editBill(Bill bill)throws Exception {
        EditBillSO so = new EditBillSO();
        so.execute(bill);
    }


    public List<Person> getAllPersons() throws Exception{
        GetAllPersonsSO so = new GetAllPersonsSO();
        so.execute(null);
        return so.getPersons();
    }

    public List<Employee> getAllEmployes() throws Exception{
        GetAllEmployeesSO so = new GetAllEmployeesSO();
        so.execute(null);
        return so.getEmployees();
    }

    public List<Bill> searchBills(List<Object> args) throws Exception{
        SearchBillSO so = new SearchBillSO();
        so.execute(args);
        return so.getBills();
    }

    public List<Person> searchPerson(Person searchingPerson) throws Exception{
        SearchPersonSO so = new SearchPersonSO();
        so.execute(searchingPerson);
        return so.getPersons();
    }

    public void deletePerson(Person p) throws Exception{
        DeletePersonSO so = new DeletePersonSO();
        so.execute(p);
    }

    public void editPerson(Person p) throws Exception{
       EditPersonSO so = new EditPersonSO();
       so.execute(p);
    }

    public void addQualification(Qualification q) throws Exception{
        InsertQualificationSO so = new InsertQualificationSO();
        so.execute(q);
    }

    public Long createBill() throws Exception{
        CreateBillSO so = new CreateBillSO();
        so.execute(null);
        return so.getCreatedId();
    }

    public void updateBill(Bill bill) throws Exception{
        UpdateBillSO so = new UpdateBillSO();
        so.execute(bill);
    }

    public void deleteBill(Bill bill) throws Exception{
        DeleteBillSO so = new DeleteBillSO();
        so.execute(bill);
    }

    public Long createPerson() throws Exception{
        CreatePersonSO so = new CreatePersonSO();
        so.execute(null);
        return so.getCreatedId();
    }

    public void updatePerson(Person person) throws Exception{
        UpdatePersonSO so = new UpdatePersonSO();
        so.execute(person);
    }

}
