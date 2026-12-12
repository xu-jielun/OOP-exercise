package service;

import model.Customer;

public class SmsNotifier implements INotifier {
    @Override
    public void notify(Customer c, String message){
        System.out.println("[SMS -> " + c.getPhone() + "] " + message);
    }
}
