package com.example.demo.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Entity.Product;
import com.example.demo.Repository.BrandRepository;
import com.example.demo.Repository.ProductVariantRepository;
import com.example.demo.Service.ProductService;

@Controller
public class ProductController {

    @Autowired
    ProductService productServ;

    @Autowired
    BrandRepository brandrepo;

    @Autowired
    ProductVariantRepository provariantrepo;

    // 🔹 NORMAL PRODUCTS + FILTERS
    @GetMapping("/products")
    public String getProducts(
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String brand,
            Model m) {

        List<Product> products = productServ.getFilteredProducts(sort, color, brand);

        m.addAttribute("products", products);
        m.addAttribute("brands", brandrepo.findAll());
        m.addAttribute("colors", provariantrepo.findDistinctColors());

        return "product";
    }

    // 🔹 CATEGORY → PRODUCTS
    @GetMapping("/products/{id}")
    public String getProductsByCategory(
            @PathVariable int id,@RequestParam(required = false) String sort,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String brand,
            Model m) {

    
        List<Product> products = productServ.getFilteredProductsByCategory(id, sort, color, brand);
        
        if ("price_low".equals(sort)) {
        	products.sort(java.util.Comparator.comparing(Product::getPrice));
        } else if ("price_high".equals(sort)) {
        	products.sort(java.util.Comparator.comparing(Product::getPrice).reversed());
        }

        m.addAttribute("products", products);
        m.addAttribute("brands", brandrepo.findAll());
        m.addAttribute("colors", provariantrepo.findDistinctColors());
        m.addAttribute("categoryId", id);   // 👈 ADD THIS LINE HERE


        return "product";
    }}