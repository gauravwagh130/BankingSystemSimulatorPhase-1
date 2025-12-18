package com.bankingsystem.controller;

import com.bankingsystem.model.*;
import com.bankingsystem.service.AccountService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/accounts")
public class AccountController {
    private final AccountService accountService;
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    private static final Logger logger = LoggerFactory.getLogger(AccountController.class);
    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody CreateAccountRequestDto dto) {
        Account acc = accountService.createAccount(dto.getHolderName());
        logger.info("POST /api/accounts called");
        return ResponseEntity.status(HttpStatus.CREATED).body(acc);

    }

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        logger.info("GET /api/accounts called");
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @GetMapping(value = "/{accountNumber}")
    public ResponseEntity<Account> getAccountByAccountNumber(@PathVariable String accountNumber) {
        logger.info("GET /api/accounts called");
        Account acc = accountService.getAccountByAccountNumber(accountNumber);
        return ResponseEntity.ok(acc);
    }

    @PutMapping(value = "/{accountNumber}/{status}")
    public ResponseEntity<AccountResponseDto> updateAccountStatus(@PathVariable String accountNumber, @Valid @RequestBody UpdateAccountStatusDto dto) {
        logger.info("PUT /api/accounts called");
        Account acc = accountService.updateAccountStatus(accountNumber, dto.getStatus());
        AccountResponseDto response = new AccountResponseDto(acc.getHolderName(), acc.getAccountNumber(), acc.getBalance(), acc.getStatus());
        return ResponseEntity.ok(response);
    }

    @PutMapping(value = "/{accountNumber}/deposit")
    public ResponseEntity<AccountResponseDto> deposit(@PathVariable String accountNumber, @Valid @RequestBody AmountRequestDto dto) {
        logger.info("PUT /api/accounts/{}/deposit called", accountNumber);
        Account acc = accountService.deposit(accountNumber, dto.getAmount());
        AccountResponseDto response = new AccountResponseDto(acc.getHolderName(), acc.getAccountNumber(), acc.getBalance());
        return ResponseEntity.ok(response);
    }


    @GetMapping(value = "/{accountNumber}/transactions")
    public ResponseEntity<List<Transaction>> getTransactionsByAccountNumber(@PathVariable String accountNumber) {
        logger.info("GET /api/accounts/{}/transactions called", accountNumber);
        return ResponseEntity.ok(accountService.getTransactionsByAccountNumber(accountNumber));
    }

    @PutMapping(value = "/{accountNumber}/withdraw")
    public ResponseEntity<AccountResponseDto> withdraw(@PathVariable String accountNumber, @Valid @RequestBody AmountRequestDto dto) {
        logger.info("PUT /api/accounts/{}/withdraw called", accountNumber);
        Account acc = accountService.withdraw(accountNumber, dto.getAmount());
        AccountResponseDto response = new AccountResponseDto(acc.getHolderName(), acc.getAccountNumber(), acc.getBalance());
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/transfer")
    public ResponseEntity<Transaction> transfer(@Valid @RequestBody TransferRequestDto dto) {
        logger.info("POST /api/transfers called");
        Transaction transaction = accountService.transfer(dto.getSourceAccount(), dto.getDestinationAccount(), dto.getAmount());
        return ResponseEntity.ok(transaction);
    }


}
