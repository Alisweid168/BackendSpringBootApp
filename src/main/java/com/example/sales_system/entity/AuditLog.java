package com.example.sales_system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Entity
@Table(name = "audit_logs")
@Data
@AllArgsConstructor
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String operation;

    @Column(name = "transaction_id")
    private Long transactionId;

    @Column(name = "old_quantity")
    private Integer oldQuantity;

    @Column(name = "new_quantity")
    private Integer newQuantity;

    @Column(name = "old_price")
    private Double oldPrice;

    @Column(name = "new_price")
    private Double newPrice;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    @PrePersist
    protected void onCreate() {
        timestamp = LocalDateTime.now();
    }

    // Constructors
    public AuditLog() {}

    public AuditLog(String operation, Long transactionId, Integer oldQuantity, Integer newQuantity, Double oldPrice, Double newPrice) {
        this.operation = operation;
        this.transactionId = transactionId;
        this.oldQuantity = oldQuantity;
        this.newQuantity = newQuantity;
        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
    }
}