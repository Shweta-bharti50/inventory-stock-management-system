package com.jsp.stock.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.jsp.stock.Repository.ProductRepository;
import com.jsp.stock.Repository.PurchaseRepository;
import com.jsp.stock.Service.PurchaseService;

@Controller
public class PurchaseController {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private PurchaseRepository purchaseRepo;

    @Autowired
    private PurchaseService purchaseService;

    @GetMapping("/purchase")
    public String purchasePage(Model model) {
        model.addAttribute("products", productRepo.findAll());
        model.addAttribute("purchases", purchaseRepo.findAll());
        return "purchase"; 
    }

    @PostMapping("/addPurchase")
    public String addPurchase(@RequestParam Long productId,
                              @RequestParam int quantity,
                              @RequestParam double price) {

        purchaseService.addPurchase(productId, quantity, price);
        return "redirect:/purchase";
    }
}