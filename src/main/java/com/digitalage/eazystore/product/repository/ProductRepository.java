package com.digitalage.eazystore.product.repository;

import com.digitalage.eazystore.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
