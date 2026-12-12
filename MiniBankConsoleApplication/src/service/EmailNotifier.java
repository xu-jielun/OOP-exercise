package service;

import model.Customer;

public class EmailNotifier implements INotifier {
    @Override
    public void notify(Customer c, String message){
        System.out.println("[EMAIL -> " + c.getEmail() + "] " + message);
    }
}
