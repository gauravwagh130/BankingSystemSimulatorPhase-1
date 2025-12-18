package com.bankingsystem.service;

import com.bankingsystem.repository.AccountRepository;
import com.bankingsystem.repository.TransactionRepository;
import com.bankingsystem.exception.AccountNotFoundException;
import com.bankingsystem.exception.InsufficientBalanceException;
import com.bankingsystem.exception.InvalidAmountException;
import com.bankingsystem.model.Account;
import com.bankingsystem.model.Transaction;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private AccountServiceImpl accountService;

    private Account account;

    @BeforeEach
    void setup() {
        account = new Account();
        account.setAccountNumber("GW1329");
        account.setHolderName("Gaurav Wagh");
        account.setBalance(1000.0);
        account.setStatus("ACTIVE");
        account.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void testCreateAccount() {
        when(accountRepository.save(any(Account.class))).thenReturn(account);

        Account result = accountService.createAccount("Gaurav Wagh");

        assertNotNull(result);
        assertEquals("ACTIVE", result.getStatus());
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void testCreateAccount_invalidName() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.createAccount(""));
    }

    @Test
    void TestGetAccountByAccountNumber_success() {
        when(accountRepository.findByAccountNumber("GW1329"))
                .thenReturn(Optional.of(account));

        Account result = accountService.getAccountByAccountNumber("GW1329");

        assertEquals("GW1329", result.getAccountNumber());
    }

    @Test
    void testGetAccount_notFound() {
        when(accountRepository.findByAccountNumber("XYZ"))
                .thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class,
                () -> accountService.getAccountByAccountNumber("XYZ"));
    }

    @Test
    void testDeposit_Success() {
        when(accountRepository.findByAccountNumber("GW1329"))
                .thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class)))
                .thenReturn(account);

        Account result = accountService.deposit("GW1329", 500.0);

        assertEquals(1500.0, result.getBalance());
        verify(transactionRepository, times(1))
                .save(any(Transaction.class));
    }

    @Test
    void testDeposit_invalidAmount() {
        when(accountRepository.findByAccountNumber("GW1329"))
                .thenReturn(Optional.of(account));

        assertThrows(InvalidAmountException.class,
                () -> accountService.deposit("GW1329", -100.0));
    }

    @Test
    void testWithdraw_Success() {
        when(accountRepository.findByAccountNumber("GW1329"))
                .thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class)))
                .thenReturn(account);

        Account result = accountService.withdraw("GW1329", 500.0);

        assertEquals(500.0, result.getBalance());
        verify(transactionRepository, times(1))
                .save(any(Transaction.class));
    }

    // ---------------- WITHDRAW INSUFFICIENT BALANCE ----------------
    @Test
    void testWithdraw_InsufficientBalance() {
        when(accountRepository.findByAccountNumber("GW1329"))
                .thenReturn(Optional.of(account));

        assertThrows(InsufficientBalanceException.class,
                () -> accountService.withdraw("GW1329", 2000.0));
    }


    @Test
    void testTransfer() {
        Account destination = new Account();
        destination.setAccountNumber("DEF5678");
        destination.setBalance(500.0);
        destination.setStatus("ACTIVE");

        when(accountRepository.findByAccountNumber("GW1329"))
                .thenReturn(Optional.of(account));
        when(accountRepository.findByAccountNumber("DEF5678"))
                .thenReturn(Optional.of(destination));
        when(accountRepository.save(any(Account.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Transaction txn = accountService.transfer(
                "GW1329", "DEF5678", 300.0);

        assertNotNull(txn);
        assertEquals("TRANSFER", txn.getType());
        verify(transactionRepository, times(1))
                .save(any(Transaction.class));
    }
    @Test
    void testTransfer_sameAccount() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.transfer("GW1329", "GW1329", 100.0));
    }
    @Test
    void testGetAllAccounts_success() {
        Account acc1 = new Account();
        acc1.setAccountNumber("A1");

        Account acc2 = new Account();
        acc2.setAccountNumber("A2");

        when(accountRepository.findAll())
                .thenReturn(List.of(acc1, acc2));

        List<Account> accounts = accountService.getAllAccounts();

        assertEquals(2, accounts.size());
        verify(accountRepository, times(1)).findAll();
    }
    @Test
    void testGetTransactionsByAccountNumber() {
        Transaction t1 = new Transaction();
        t1.setTransactionId("TXN1");

        Transaction t2 = new Transaction();
        t2.setTransactionId("TXN2");

        when(transactionRepository
                .findBySourceAccountOrDestinationAccount("GW1329", "GW1329"))
                .thenReturn(List.of(t1, t2));

        List<Transaction> transactions =
                accountService.getTransactionsByAccountNumber("GW1329");

        assertEquals(2, transactions.size());
        verify(transactionRepository, times(1))
                .findBySourceAccountOrDestinationAccount("GW1329", "GW1329");
    }
    @Test
    void testUpdateAccountStatus() {
        when(accountRepository.findByAccountNumber("GW6327"))
                .thenReturn(Optional.of(account));

        Account updated = accountService.updateAccountStatus("GW6327", "INACTIVE");

        assertNotNull(updated);
        assertEquals("INACTIVE", updated.getStatus());
        verify(accountRepository, times(1)).save(account);
    }
}

