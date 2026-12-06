package com.example.expense_tracker.entity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "expenses")
public class Expense{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    public Expense(){

    };

    public Expense(String description, BigDecimal amount, String category) {
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    // getters and setters
    public Long getId() {
        return this.id;
    }

    public String getDescription() {
        return this.description;
    }

    public BigDecimal getAmount () {
        return this.amount;
    }

    public String getCategory () {
        return this.category;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public void setDescription (String description) {
        this.description = description;
    }

    public void setAmount (BigDecimal amount) {
        this.amount = amount;
    }

    public void setCategory (String category) {
        this.category = category;
    }
    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = Instant.now();
        }
    }

}