package com.jsp.stock.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jsp.stock.Repository.ProductRepository;
import com.jsp.stock.Repository.SalesRepository;
import com.jsp.stock.Service.SalesService;

@Controller
public class SalesController {

	@Autowired
	private SalesRepository salesRepo;

	@Autowired
	private ProductRepository productRepo;

	@Autowired
	private SalesService salesService;

	@GetMapping("/sales")
	public String salesPage(Model model) {
		model.addAttribute("sales", salesRepo.findAll());
		model.addAttribute("products", productRepo.findAll());
		return "sales";
	}

	@PostMapping("/addSale")
	public String addSale(@RequestParam Long productId, @RequestParam int quantity, @RequestParam double price) {

		salesService.addSale(productId, quantity, price);
		return "redirect:/sales";
	}
}
