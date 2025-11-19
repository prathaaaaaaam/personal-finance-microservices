package com.pratham.transaction.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TransactionRequest {
    private String type;
    private String category;
    private BigDecimal amount;
    private LocalDate date;
    private String description;

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
