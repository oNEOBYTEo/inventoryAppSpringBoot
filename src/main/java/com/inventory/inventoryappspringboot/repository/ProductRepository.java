package com.inventory.inventoryappspringboot.repository;

import com.inventory.inventoryappspringboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}