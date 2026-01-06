package com.pack1;

import java.sql.Date;

public class TransactionBean {

    private String accNo;
    private double amount;
    private int transactionId;
    private Date transactionTime;

    public TransactionBean() {}

    public TransactionBean(String accNo, double amount, int transactionId, Date transactionTime) {
        this.accNo = accNo;
        this.amount = amount;
        this.transactionId = transactionId;
        this.transactionTime = transactionTime;
    }

    // Getters & Setters
    public String getAccNo() { return accNo; }
    public void setAccNo(String accNo) { this.accNo = accNo; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    public Date getTransactionTime() { return transactionTime; }
    public void setTransactionTime(Date transactionTime) { this.transactionTime = transactionTime; }

    @Override
    public String toString() {
        return "TransactionBean [accNo=" + accNo + ", amount=" + amount + ", transactionId=" + transactionId +
               ", transactionTime=" + transactionTime + "]";
    }
}
