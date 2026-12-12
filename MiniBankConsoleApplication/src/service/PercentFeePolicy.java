package service;

import model.Transaction;

public class PercentFeePolicy implements IFeePolicy {
    private final double percent;

    public PercentFeePolicy(double percent){
        this.percent = percent;
    }

    @Override
    public double calculateFee(Transaction t){
        return t.getAmount() * percent;
    }
}
