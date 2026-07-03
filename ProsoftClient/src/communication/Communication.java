/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.net.Socket;

/**
 *
 * @author Korisnik
 */
public class Communication {
    private static Communication instance;
    private Socket socket;
    
    private Communication(){}
    
    public static Communication getInstance(){
        if (instance == null) instance = new Communication();
        return instance;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }
    
    public Response login(Request request)throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za prijavom na sistem je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response getAllPersonCategories(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtev za ucitavanjem kategorija osoba je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response getAllPersons(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za ucitavanjem liste osoba je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response getAllTicketTypes(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za ucitavanjem liste tipova karata je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response getAllBills(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za ucitavanjem liste racuna je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response editBill(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za izmenom racuna je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response getAllEmployees(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za ucitavanjem liste zaposlenih je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response searchBills(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za pretragom racuna je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response searchPerson(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za pretragom osobe je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response deletePerson(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za brisanjem osobe je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response editPerson(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za izmenom osobe je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response addQualification(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za ubacivanjem strucne spreme je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response createBill(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za kreiranjem racuna je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response updateBill(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za pamcenjem racuna je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response deleteBill(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za brisanjem racuna je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response createPerson(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za kreiranjem osobe je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response updatePerson(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za pamcenjem osobe je poslat...");
        return (Response) new Receiver(socket).receive();
    }
}
