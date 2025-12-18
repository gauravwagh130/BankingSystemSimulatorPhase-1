package com.bankingsystem.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountResponseDto {
    private String holderName;
    private String accountNumber;
    private Double balance;
    private String status;

    public AccountResponseDto(String holderName, String accountNumber, Double balance) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.balance = balance;

    }
    public AccountResponseDto(String holderName, String accountNumber, Double balance, String status) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.status = status;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}

