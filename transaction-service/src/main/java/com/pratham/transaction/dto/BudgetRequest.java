package com.pratham.transaction.dto;

import java.math.BigDecimal;

public class BudgetRequest {

    private int month;
    private int year;
    private BigDecimal limitAmount;

    public int getMonth() { return month; }
    public void setMonth(int month) { this.month = month; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public BigDecimal getLimitAmount() { return limitAmount; }
    public void setLimitAmount(BigDecimal limitAmount) { this.limitAmount = limitAmount; }
}
