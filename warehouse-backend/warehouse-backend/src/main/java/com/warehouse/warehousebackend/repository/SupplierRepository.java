package com.warehouse.warehousebackend.repository;

import com.warehouse.warehousebackend.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
}