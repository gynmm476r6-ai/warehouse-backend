package com.warehouse.warehousebackend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "supplier")
@Data
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SupplierID")
    private Integer supplierId;
    private String name;
    private String phone;
    private String email;
    private String address;
    @Column(name = "contact_name")
    private String contactName;
}