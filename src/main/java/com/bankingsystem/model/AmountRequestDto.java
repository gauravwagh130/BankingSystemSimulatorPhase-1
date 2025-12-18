package com.bankingsystem.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AmountRequestDto {

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than zero")
    private Double amount;

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
