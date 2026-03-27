package com.jsp.stock.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.jsp.stock.Service.InvoiceService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class InvoiceController {

	@Autowired
	private InvoiceService service;

	@GetMapping("/invoice/{id}")
	public void generateInvoice(@PathVariable Long id, HttpServletResponse response) throws Exception {
		service.generateInvoice(id, response);
	}
}
