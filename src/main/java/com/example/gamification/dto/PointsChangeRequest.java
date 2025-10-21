package com.example.gamification.dto;

import jakarta.validation.constraints.NotNull;

public class PointsChangeRequest {
    @NotNull
    private Long amount;

    private String reason;

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}


