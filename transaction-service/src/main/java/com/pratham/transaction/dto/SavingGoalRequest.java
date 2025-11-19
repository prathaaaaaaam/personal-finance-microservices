package com.pratham.transaction.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class SavingGoalRequest {

    private String name;
    private BigDecimal targetAmount;
    private LocalDate targetDate;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getTargetAmount() { return targetAmount; }
    public void setTargetAmount(BigDecimal targetAmount) { this.targetAmount = targetAmount; }

    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }
}
