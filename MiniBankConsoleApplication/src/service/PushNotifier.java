package service;

import model.Customer;

public class PushNotifier implements INotifier {
    @Override
    public void notify(Customer c, String message){
        System.out.println("[PUSH -> " + c.getFullName() + "] " + message);
    }
}
