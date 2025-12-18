package com.bankingsystem.service;

import com.bankingsystem.model.Account;
import com.bankingsystem.model.Transaction;

import java.util.List;

public interface AccountService {
        Account createAccount(String holderName);
        List<Account> getAllAccounts();
        Account getAccountByAccountNumber(String accountNumber);
        Account deposit(String accountNumber, Double amount);
        Account withdraw(String accountNumber, Double amount);
        Account updateAccountStatus(String accountNumber, String status);
        Transaction transfer(String sourceAccount, String destinationAccount, Double amount);
        List<Transaction> getTransactionsByAccountNumber(String accountNumber);
}
