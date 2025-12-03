package com.mw.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mw.restapi.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
