/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;

import domain.Employee;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public class ServerThread extends Thread{
    private ServerSocket serverSocket;
    private List<HandleClientThread> clients;
    
    public ServerThread() throws IOException {
        serverSocket=new ServerSocket(9000);
        clients=new ArrayList<>();
    }
    
    @Override
    public void run(){
        while(!serverSocket.isClosed()){
            try {
                System.out.println("Waiting for a client...");
                Socket socket=serverSocket.accept();
                System.out.println("Connected with client.");
                
                HandleClientThread thread=new HandleClientThread(socket,this);
                thread.start();
                clients.add(thread);
                System.out.println("Client connected!");
            } catch (IOException ex) {
                ex.printStackTrace();
            } 
        }
        stopAllThreads();
    }

    private void stopAllThreads() {
        for (HandleClientThread client : clients) {
            try {
                client.getSocket().close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    public List<HandleClientThread> getClients() {
        return clients;
    }

    void removeClient(HandleClientThread client) {
        clients.remove(client);
    }
    
    public boolean isEmployeeLoggedIn(Employee emp) {
    for (HandleClientThread client : clients) {
        if (client.getEmployee() != null && 
            client.getEmployee().getUsername().equals(emp.getUsername()) &&
            client.getEmployee().getPassword().equals(emp.getPassword())) {
            return true;
        }
    }
    return false;
}
     
}
