package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Entity.Product;
import com.example.demo.Repository.ProductRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    ProductRepository productRepo;

	
    
    @PostMapping("/add")
    public String addToCart(@RequestParam int productId, HttpSession session) {

    	
    	
        // 🔥 CHECK LOGIN FIRST
		/*
		 * Object user = session.getAttribute("loggedInUser");
		 * 
		 * if (user == null) { return "redirect:/login"; // 🚫 redirect if not logged in
		 * }
		 */           
        Product product = productRepo.findById(productId).orElse(null);

        if (product == null) {
            return "redirect:/products";
        }

        Map<Product, Integer> cart = (Map<Product, Integer>) session.getAttribute("cart");

        if (cart == null) {
            cart = new HashMap<>();
        }

        // ✅ CHECK if exists
        cart.put(product, cart.getOrDefault(product, 0) + 1);

        session.setAttribute("cart", cart);

        return "redirect:/cart/show";
    }
    
    
    
    
    
    @GetMapping("/show")
    public String viewCart(HttpSession session, Model model) {

        

        Map<Product, Integer> cart = (Map<Product, Integer>) session.getAttribute("cart");

        if (cart == null) {
            cart = new HashMap<>();
        }

        double total = 0;

        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }

        session.setAttribute("totalAmount", total);
        model.addAttribute("cart", cart);
        model.addAttribute("total", total);

        return "cart";
    }
    // ✅ REMOVE ITEM (IMPORTANT)
    @GetMapping("/remove")
    public String removeFromCart(@RequestParam int productId, HttpSession session) {

        Map<Product, Integer> cart = (Map<Product, Integer>) session.getAttribute("cart");

        if (cart != null) {
            Product product = productRepo.findById(productId).orElse(null);
            cart.remove(product);
        }

        session.setAttribute("cart", cart);

        return "redirect:/cart/show";
    }    
	/*
	 * @GetMapping("/decrease") public String decrease(@RequestParam int productId,
	 * HttpSession session) {
	 * 
	 * List<Product> cart = (List<Product>) session.getAttribute("cart");
	 * 
	 * if (cart != null) { for (int i = 0; i < cart.size(); i++) { if
	 * (cart.get(i).getProductId() == productId) { cart.remove(i); // remove ONLY
	 * one break; } } }
	 * 
	 * session.setAttribute("cart", cart);
	 * 
	 * return "redirect:/cart/show"; }
	 */    
    
    
    
    @GetMapping("/decrease")
    public String decrease(@RequestParam int productId, HttpSession session) {

        Map<Product, Integer> cart = (Map<Product, Integer>) session.getAttribute("cart");

        if (cart != null) {
            Product product = productRepo.findById(productId).orElse(null);

            if (product != null && cart.containsKey(product)) {

                int qty = cart.get(product);

                if (qty > 1) {
                    cart.put(product, qty - 1);
                } else {
                    cart.remove(product);
                }
            }
        }

        session.setAttribute("cart", cart);

        return "redirect:/cart/show";
    }
    
    @GetMapping("/increase")
    public String increase(@RequestParam int productId, HttpSession session) {

        Map<Product, Integer> cart = (Map<Product, Integer>) session.getAttribute("cart");

        if (cart != null) {
            Product product = productRepo.findById(productId).orElse(null);

            if (product != null) {
                cart.put(product, cart.getOrDefault(product, 0) + 1);
            }
        }

        session.setAttribute("cart", cart);

        return "redirect:/cart/show";
    }
    
	/*
	 * @GetMapping("/increase") public String increase(@RequestParam int productId,
	 * HttpSession session) {
	 * 
	 * List<Product> cart = (List<Product>) session.getAttribute("cart");
	 * 
	 * if (cart != null) { Product product =
	 * productRepo.findById(productId).orElse(null); if (product != null) {
	 * cart.add(product); // add one more } }
	 * 
	 * session.setAttribute("cart", cart);
	 * 
	 * return "redirect:/cart/show"; }
	 */
}