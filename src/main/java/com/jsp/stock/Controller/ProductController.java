package com.jsp.stock.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jsp.stock.Entity.Product;
import com.jsp.stock.Repository.ProductRepository;
import com.jsp.stock.Service.ProductService;

import org.springframework.ui.Model;

@Controller
public class ProductController {

	@Autowired
	private ProductService service;
	
	@Autowired
	private ProductRepository productRepository;

	@GetMapping("/products")
	public String list(Model model) {
		model.addAttribute("products", service.getAll());
		return "products";
	}

	@PostMapping("/saveProduct")
	public String save(@ModelAttribute Product product) {
		service.save(product);
		return "redirect:/products";
	}
	
	@GetMapping("/search")
	public String search(@RequestParam String keyword, Model model) {
	    model.addAttribute("products", productRepository.findByNameContaining(keyword));
	    return "products";
	}
}