package service;

import model.Transaction;

public class FlatFeePolicy implements IFeePolicy {
    private final double fee;

    public FlatFeePolicy(double fee){
        this.fee = fee;
    }

    @Override
    public double calculateFee(Transaction t){
        return fee;
    }
}
