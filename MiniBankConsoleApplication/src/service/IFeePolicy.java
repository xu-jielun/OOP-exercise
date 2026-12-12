package service;

import model.Transaction;

public interface IFeePolicy {
    double calculateFee(Transaction t);
}
