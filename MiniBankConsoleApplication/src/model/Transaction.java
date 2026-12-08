package model;

import java.time.LocalDateTime;

public class Transaction implements Comparable<Transaction> {
    private final String transactionID;
    private final TransactionType type;
    private final double amount;
    private final LocalDateTime timestamp;
    private final TransactionStatus status;
    private final String fromAccount;
    private final String toAccount;
    private final String note;
    
 public Transaction(String transactionID, TransactionType type, double amount, LocalDateTime timestamp, TransactionStatus status, String fromAccount, String toAccount, String note){
    if(amount <= 0){
        throw new IllegalArgumentException("So tien giao dich phai lon hon 0");
    }
   
    this.transactionID = transactionID;
    this.type = type;
    this.amount = amount;
    this.timestamp = timestamp;
    this.status = status;
    this.fromAccount = fromAccount;
    this.toAccount = toAccount;
    this.note=note;
 }

 public String getTransactionID(){
    return transactionID;
 }

 public TransactionType getType(){
    return type;
 }

 public double getAmount(){
    return amount;
 }

 public LocalDateTime getTimestamp(){
    return timestamp;
 }

 public TransactionStatus getStatus(){
    return status;
 }

 public String getFromAccount(){
    return fromAccount;
 }

 public String getToAccount(){
    return toAccount;
 }

 public String getNote(){
    return note;
 }

 @Override
 public int compareTo(Transaction other){
    return this.timestamp.compareTo(other.timestamp);
 }

 @Override
 public String toString(){
 return "Transaction[" + transactionID + "," + type + "," + amount + "," + timestamp + "," + status + "," + fromAccount + "," + toAccount + "," + note + "]";
 }
}
