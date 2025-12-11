package com.org.phasezero_catalog_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.phasezero_catalog_service.entity.Product;

public interface ProductRepository  extends JpaRepository<Product, Long> {

}
