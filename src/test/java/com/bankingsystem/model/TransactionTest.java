package com.bankingsystem.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

public class TransactionTest {
    @Test
    public void testConstructor() {
        LocalDateTime now = LocalDateTime.now();
        Transaction transaction = new Transaction(
                "TXN",
                "TRANSFER",
                1000.0,
                now,
                "SUCCESS",
                "GW1329",
                "AB1234"
        );
        assertEquals("TXN", transaction.getTransactionId());
        assertEquals("TRANSFER", transaction.getType());
        assertEquals(1000.0, transaction.getAmount(), 0);
        assertEquals(now, transaction.getTimestamp());
        assertEquals("SUCCESS", transaction.getStatus());
        assertEquals("GW1329", transaction.getSourceAccount());
        assertEquals("AB1234", transaction.getDestinationAccount());
    }
    @Test
    public void testGetterAndSetter() {
        LocalDateTime now = LocalDateTime.now();
        Transaction transaction = new Transaction();
        transaction.setId("1");
        transaction.setTransactionId("TXN");
        transaction.setType("TRANSFER");
        transaction.setAmount(1000.0);
        transaction.setTimestamp(now);
        transaction.setStatus("SUCCESS");
        transaction.setSourceAccount("GW1329");
        transaction.setDestinationAccount("AB1234");

        assertEquals("1", transaction.getId());
        assertEquals("TXN", transaction.getTransactionId());
        assertEquals("TRANSFER", transaction.getType());
        assertEquals(1000.0, transaction.getAmount(), 0);
        assertEquals(now, transaction.getTimestamp());
        assertEquals("SUCCESS", transaction.getStatus());
        assertEquals("GW1329", transaction.getSourceAccount());
        assertEquals("AB1234", transaction.getDestinationAccount());
    }
    @Test
    public void testDefaultConstructor(){
        Transaction transaction = new Transaction();
        assertNull(transaction.getTransactionId());
        assertNull(transaction.getType());
        assertNull(transaction.getAmount());
        assertNull(transaction.getTimestamp());
        assertNull(transaction.getStatus());
        assertNull(transaction.getSourceAccount());
        assertNull(transaction.getDestinationAccount());

    }
}
