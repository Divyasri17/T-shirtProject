package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Repository.CartRepository;
import com.example.demo.Service.PaymentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PaymentContoller {

    @Autowired
    PaymentService paymentService;

    @Autowired
    CartRepository cartRepo;
        
    @GetMapping("/checkout")
    public String checkoutPage(HttpSession session, Model model) {

        Double total = (Double) session.getAttribute("totalAmount");

        if (total == null) {
            total = 0.0;
        }

        model.addAttribute("totalAmount", total);

        return "Payment";
    }
    
    
    @PostMapping("/payment/save")
    public String placeOrder(@RequestParam("paymentType") String paymentMethod,
                             HttpSession session) {

        Double total = (Double) session.getAttribute("totalAmount");

        if (total == null) {
            total = 0.0;
        }

        paymentService.placeOrder(paymentMethod, total);

        return "redirect:/success";
    }
    @GetMapping("/success")
    public String successPage() {
        return "OrderConfirmed";
    }
}