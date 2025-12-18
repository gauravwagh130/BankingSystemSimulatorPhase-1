package com.bankingsystem.model;

public class UpdateAccountStatusDto {
    private String status;

    public UpdateAccountStatusDto(String status) {
        this.status = status;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
