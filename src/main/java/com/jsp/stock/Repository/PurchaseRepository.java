package com.jsp.stock.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.stock.Entity.Purchase;

public interface PurchaseRepository extends JpaRepository<Purchase, Long>{

}
