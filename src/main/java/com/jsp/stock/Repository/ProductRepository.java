package com.jsp.stock.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.stock.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

	List<Product> findByNameContaining(String keyword);
}
