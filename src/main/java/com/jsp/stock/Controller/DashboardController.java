package com.jsp.stock.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.jsp.stock.Repository.ProductRepository;
import com.jsp.stock.Repository.SalesRepository;

@Controller
public class DashboardController {

	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private SalesRepository salesRepository;
	
	@GetMapping("/dashboard")
	public String dashboard(Model model) {
		 model.addAttribute("totalProducts", productRepository.count());
	        model.addAttribute("totalSales", salesRepository.count());
	        return "dashboard";
	}
}
