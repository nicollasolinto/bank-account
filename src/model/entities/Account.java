package model.entities;

import model.exceptions.DepositException;
import model.exceptions.WithdrawException;

public class Account {

    private Integer number;
    private String holder;
    private Double balance;
    private Double withdrawLimit;

    public Account () {
    }

    public Account(Integer number, String holder, Double balance, Double withdrawLimit) {
        if (number <= 0) {
            throw new IllegalArgumentException("The account number must be greater than zero");
        }
        if (holder.isBlank()) {
            throw new IllegalArgumentException("The holder's name cannot be empty");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("The initial balance cannot be negative");
        }
        if (withdrawLimit < 0) {
            throw new IllegalArgumentException("The withdrawal limit cannot be negative");
        }
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void changeWithdrawLimit(double amount) throws WithdrawException {
        if (amount < 0) {
            throw new WithdrawException("The withdrawal limit cannot be negative");
        }
        withdrawLimit = amount;
    }

    public void deposit(Double amount) throws DepositException {
        if (amount <= 0) {
            throw new DepositException("The deposit amount cannot be equal to or less than zero");
        }
        balance += amount;
    }

    public void withdraw(Double amount) throws WithdrawException {
        if (amount > withdrawLimit) {
            throw new WithdrawException("The amount exceeds withdraw limit");
        }
        if (amount > balance) {
            throw new WithdrawException("Not enough balance");
        }

        balance -= amount;
    }

    @Override
    public String toString() {
        return "Account data:\n"
                + "Number: "
                + getNumber()
                + ", holder: "
                + getHolder()
                + ", balance: $ "
                + String.format("%.2f", getBalance())
                + " and withdraw limit: $ "
                + String.format("%.2f", getWithdrawLimit());
    }
}
