package com.bankingsystem.service;

import com.bankingsystem.exception.AccountNotFoundException;
import com.bankingsystem.exception.InsufficientBalanceException;
import com.bankingsystem.exception.InvalidAmountException;
import com.bankingsystem.model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.bankingsystem.repository.AccountRepository;
import com.bankingsystem.repository.TransactionRepository;
import com.bankingsystem.model.Account;
import org.springframework.transaction.annotation.Transactional;


import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService{
    private static final SecureRandom random = new SecureRandom();

    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;
    public AccountServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    Logger logger = LoggerFactory.getLogger(AccountServiceImpl.class);

    @Override
    public Account createAccount(String holderName) {
        logger.info("Create account request received");
        if (holderName == null || holderName.trim().isEmpty()) {
            logger.warn("Create account failed: holderName is empty");
            throw new IllegalArgumentException("holderName cannot be null or empty");
        }
        Account account = new Account();
        String accountNum = generateAccountNumber(holderName);
        account.setAccountNumber(accountNum);
        account.setHolderName(holderName);
        account.setBalance(0.0);
        account.setStatus("ACTIVE");
        account.setCreatedAt(LocalDateTime.now());
        Account acc = accountRepository.save(account);
        logger.info("Account created successfully: accountNumber={}", acc.getAccountNumber());
        return acc;
    }

    @Override
    public List<Account> getAllAccounts() {
        logger.info("Getting all accounts");
        return  accountRepository.findAll();
    }

    @Override
    public Account getAccountByAccountNumber(String accountNumber) {
        logger.info("fetching account by account number: {}", accountNumber);
        Account acc = accountRepository.findByAccountNumber(accountNumber).orElseThrow(()->new AccountNotFoundException("Account not found: " + accountNumber));
        return acc;
    }

    @Override
    @Transactional
    public Account deposit(String accountNumber, Double amount) {
        logger.info("Deposit request: accountNumber={}, amount={}",
                accountNumber, amount);
        validateAccountNumber(accountNumber);
        Account acc =  getAccountByAccountNumber(accountNumber);
        validateAccountActive(acc);
        validateAmount(amount);
        acc.setBalance(acc.getBalance() + amount);
        accountRepository.save(acc);
        logger.info("Deposit successful for account {}: amount {}", accountNumber, amount);

        Transaction transaction = new Transaction(
                generateTransactionId(),
                "DEPOSIT",
                amount,
                LocalDateTime.now(),
                "SUCCESS",
                accountNumber,
                null
        );

        transactionRepository.save(transaction);
        return acc;
    }

    @Override
    @Transactional
    public Account withdraw(String accountNumber, Double amount) {
        logger.info("Withdraw request: accountNumber={}, amount={}", accountNumber, amount);
        validateAccountNumber(accountNumber);
        validateAmount(amount);
        Account acc = getAccountByAccountNumber(accountNumber);
        validateAccountActive(acc);
        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance for account: " + accountNumber);
        }
        acc.setBalance(acc.getBalance() - amount);
        accountRepository.save(acc);
        Transaction transaction = new Transaction(
                generateTransactionId(),
                "WITHDRAW",
                amount,
                LocalDateTime.now(),
                "SUCCESS",
                accountNumber,
                null
        );

        transactionRepository.save(transaction);
        logger.info("Withdraw successful for account {}: amount {}", acc.getAccountNumber(), amount);

        return acc;
    }

    @Override
    public Account updateAccountStatus(String accountNumber, String status) {
        logger.info("Update status request: accountNumber={}, status={}", accountNumber, status);
        validateAccountNumber(accountNumber);
        Account acc = getAccountByAccountNumber(accountNumber);
        acc.setStatus(status);
        accountRepository.save(acc);
        logger.info("Update successful for account {}: status {}", accountNumber, status);
        return acc;
    }

    @Override
    @Transactional
    public Transaction transfer(String sourceAccount, String destinationAccount, Double amount) {
        logger.info("Transfer request: from={}, to={}, amount={}", sourceAccount, destinationAccount, amount);
        validateAccountNumber(sourceAccount);
        validateAccountNumber(destinationAccount);
        if (sourceAccount.equals(destinationAccount)) {
            logger.warn("Source and Destination are same. sourceAccount{}, destinationAccount{}", sourceAccount, destinationAccount);
            throw new IllegalArgumentException("source account and destination account cannot be the same");
        }
        validateAmount(amount);
        Account fromAcc = getAccountByAccountNumber(sourceAccount);
        Account toAcc = getAccountByAccountNumber(destinationAccount);
        validateAccountActive(fromAcc);
        validateAccountActive(toAcc);
        if (fromAcc.getBalance() < amount) {
            logger.warn("Insufficient balance for transfer: source={}, requested={}",
                    sourceAccount,  amount);
            throw new InsufficientBalanceException("Insufficient balance in source account: " + sourceAccount);
        }
        fromAcc.setBalance(fromAcc.getBalance() - amount);
        toAcc.setBalance(toAcc.getBalance() + amount);
        accountRepository.save(fromAcc);
        accountRepository.save(toAcc);
        Transaction transaction = generateTransaction("TRANSFER", amount, "SUCCESS", fromAcc.getAccountNumber(), toAcc.getAccountNumber());
        transactionRepository.save(transaction);
        logger.info("Transfer successful from {} to {}: amount {}, txnId={}", fromAcc.getAccountNumber(), toAcc.getAccountNumber(), amount, transaction.getTransactionId());

        return transaction;
    }

    @Override
    public List<Transaction> getTransactionsByAccountNumber(String accountNumber) {
        logger.info("Getting transactions by account number: {}", accountNumber);
        validateAccountNumber(accountNumber);
        return transactionRepository.findBySourceAccountOrDestinationAccount(accountNumber, accountNumber);
    }



    private String generateAccountNumber(String holderName) {
        String initials = Arrays.stream(holderName.trim().split("\\s+"))
                .map(s -> s.substring(0, 1).toUpperCase())
                .collect(Collectors.joining());

        int number = random.nextInt(9000) + 1000;
        return initials + number;
    }

    private String generateTransactionId() {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        int rand = random.nextInt(900) + 100;
        return "TXN-"+date+"-"+rand;
    }

    private Transaction generateTransaction(String type, Double amount, String status, String sourceAccount, String destinationAccount) {
        Transaction transaction = new Transaction();
        transaction.setTransactionId(generateTransactionId());
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setStatus(status);
        transaction.setSourceAccount(sourceAccount);
        transaction.setDestinationAccount(destinationAccount);
        return transaction;
    }

    private void validateAmount(Double amount) {
        if (amount == null || amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0");
        }
    }
    private void validateAccountActive(Account acc) {
        if (!"ACTIVE".equalsIgnoreCase(acc.getStatus())) {
            throw new IllegalArgumentException(
                    "Account is not ACTIVE: " + acc.getAccountNumber());
        }
    }
    private void validateAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be null or empty");
        }
    }

}
