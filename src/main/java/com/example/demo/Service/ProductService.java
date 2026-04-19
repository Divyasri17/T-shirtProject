package com.example.demo.Service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Product;
import com.example.demo.Repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository productrepo;
    
    public List<Product> getProductsByCategoryId(int id) {
        return productrepo.findByCategory_CategoryId(id);
    }
    
    public List<Product> getProductsByCategory(String type) {
        return productrepo.findByCategory_CategoryName(type);
    }

    public List<Product> getFilteredProducts(String sort, String color, String brand) {

        List<Product> products = productrepo.findAll();

        // 🔹 COLOR FILTER
        if (color != null && !color.isEmpty()) {
            products = products.stream()
                    .filter(p -> p.getVariants() != null &&
                            p.getVariants().stream()
                                    .anyMatch(v -> color.equalsIgnoreCase(v.getColor())))
                    .toList();
        }

        // 🔹 BRAND FILTER
        if (brand != null && !brand.isEmpty()) {
            products = products.stream()
                    .filter(p -> p.getBrand() != null &&
                            brand.equalsIgnoreCase(p.getBrand().getBrandName()))
                    .toList();
        }

        // 🔹 PRICE SORTING
        if ("price_low".equals(sort)) {
            products.sort(Comparator.comparing(Product::getPrice));
        } 
        else if ("price_high".equals(sort)) {
            products.sort(Comparator.comparing(Product::getPrice).reversed());
        }

        return products;
    }
    
    
    
    
    
    public List<Product> getFilteredProductsByCategory(int id, String sort, String color, String brand) {

        List<Product> products = productrepo.findByCategory_CategoryId(id);

        // COLOR FILTER
        if (color != null && !color.isEmpty()) {
            products = products.stream()
                    .filter(p -> p.getVariants() != null &&
                            p.getVariants().stream()
                                    .anyMatch(v -> color.equalsIgnoreCase(v.getColor())))
                    .toList();
        }

        // BRAND FILTER
        if (brand != null && !brand.isEmpty()) {
            products = products.stream()
                    .filter(p -> p.getBrand() != null &&
                            brand.equalsIgnoreCase(p.getBrand().getBrandName()))
                    .toList();
        }

        // SORT
        if ("price_low".equals(sort)) {
            products.sort(Comparator.comparing(Product::getPrice));
        } else if ("price_high".equals(sort)) {
            products.sort(Comparator.comparing(Product::getPrice).reversed());
        }

        return products;
    }
}