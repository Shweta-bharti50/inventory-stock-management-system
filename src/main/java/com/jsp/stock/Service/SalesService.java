package com.jsp.stock.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.stock.Entity.Product;
import com.jsp.stock.Entity.Sales;
import com.jsp.stock.Repository.ProductRepository;
import com.jsp.stock.Repository.SalesRepository;

@Service
public class SalesService {

	@Autowired
	private SalesRepository salesRepo;

	@Autowired
	private ProductRepository productRepo;

	public void addSale(Long productId, int qty, double price) {
		Product product = productRepo.findById(productId).orElse(null);

		product.setQuantity(product.getQuantity() - qty);

		Sales sale = new Sales();
		sale.setProduct(product);
		sale.setQuantity(qty);
		sale.setSellingPrice(price);
		sale.setDate(LocalDateTime.now());

		salesRepo.save(sale);
		productRepo.save(product);
	}
}
