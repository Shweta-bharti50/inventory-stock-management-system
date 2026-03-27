/*
 * package com.jsp.stock.Service;
 * 
 * import java.time.LocalDateTime;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.stereotype.Service;
 * 
 * import com.jsp.stock.Entity.Product; import com.jsp.stock.Entity.Purchase;
 * import com.jsp.stock.Repository.ProductRepository; import
 * com.jsp.stock.Repository.PurchaseRepository;
 * 
 * @Service public class PurchaseService {
 * 
 * @Autowired private PurchaseRepository purchaseRepo;
 * 
 * @Autowired private ProductRepository productRepo;
 * 
 * public void addPurchase(Long productId, int qty, double price) { Product
 * product = productRepo.findById(productId).orElse(null);
 * 
 * product.setQuantity(product.getQuantity() + qty);
 * 
 * Purchase purchase = new Purchase(); purchase.setProduct(product);
 * purchase.setQuantity(qty); purchase.setPurchasePrice(price);
 * purchase.setDate(LocalDateTime.now());
 * 
 * purchaseRepo.save(purchase); productRepo.save(product); } }
 */

package com.jsp.stock.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.stock.Entity.Product;
import com.jsp.stock.Entity.Purchase;
import com.jsp.stock.Repository.ProductRepository;
import com.jsp.stock.Repository.PurchaseRepository;

import java.time.LocalDateTime;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepository purchaseRepo;

    @Autowired
    private ProductRepository productRepo;

    public void addPurchase(Long productId, int qty, double price) {

        Product product = productRepo.findById(productId).orElse(null);

        if(product != null) {

            product.setQuantity(product.getQuantity() + qty);

            Purchase purchase = new Purchase();
            purchase.setProduct(product);
            purchase.setQuantity(qty);
            purchase.setPurchasePrice(price);
            purchase.setDate(LocalDateTime.now());

            purchaseRepo.save(purchase);
            productRepo.save(product);
        }
    }
}