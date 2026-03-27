package com.jsp.stock.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.stock.Entity.Sales;

public interface SalesRepository extends JpaRepository<Sales, Long>{

}
