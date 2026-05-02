package com.klu.supplierorder.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class SupplierOrder {

    @Id
    private Long id;

    private String name;
    private LocalDate orderDate;
    private String status;
    private Double amount;

    public SupplierOrder() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}