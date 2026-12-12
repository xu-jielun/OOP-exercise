package service;

import model.Transaction;

public class VipFreeFeePolicy implements IFeePolicy {
    @Override
    public double calculateFee(Transaction t){
        return 0;
    }
}
