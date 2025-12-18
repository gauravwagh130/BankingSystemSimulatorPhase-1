package com.bankingsystem.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

public class AccountTest {
    @Test
    public void testConstrcutor() {

        LocalDateTime now = LocalDateTime.now();
        Account account = new Account(
                "1",
                "GW1329",
                5000.0,
                "Gaurav Wagh",
                "ACTIVE",
                now
        );

        assertEquals("1", account.getId());
        assertEquals("GW1329", account.getAccountNumber());
        assertEquals(5000.0, account.getBalance());
        assertEquals("Gaurav Wagh", account.getHolderName());
        assertEquals("ACTIVE", account.getStatus());
        assertEquals(now, account.getCreatedAt());
    }

    @Test
    public void testGettersAndSetters() {
        LocalDateTime now = LocalDateTime.now();
        Account account = new Account();
        account.setId("1");
        account.setAccountNumber("GW1329");
        account.setBalance(5000.0);
        account.setHolderName("Gaurav Wagh");
        account.setStatus("ACTIVE");
        account.setCreatedAt(now);
        assertEquals("1", account.getId());
        assertEquals("GW1329", account.getAccountNumber());
        assertEquals(5000.0, account.getBalance());
        assertEquals("Gaurav Wagh", account.getHolderName());
        assertEquals("ACTIVE", account.getStatus());
        assertEquals(now, account.getCreatedAt());
    }

    @Test
    public void testDefaultConstructor() {
        Account account = new Account();
        assertNull(account.getId());
        assertNull(account.getAccountNumber());
        assertNull(account.getBalance());
        assertNull(account.getHolderName());
        assertNull(account.getStatus());
        assertNull(account.getCreatedAt());
    }


}
