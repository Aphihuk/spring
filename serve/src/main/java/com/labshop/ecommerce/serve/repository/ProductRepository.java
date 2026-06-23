package com.labshop.ecommerce.serve.repository;

import com.labshop.ecommerce.serve.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}
