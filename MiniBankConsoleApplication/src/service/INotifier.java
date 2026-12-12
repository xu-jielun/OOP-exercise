package service;

import model.Customer;

public interface INotifier {
    void notify(Customer c, String message);
}
