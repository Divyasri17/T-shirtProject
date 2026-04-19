package com.example.demo.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Cart;
import com.example.demo.Entity.OrderItems;
import com.example.demo.Entity.Orders;
import com.example.demo.Entity.Payment;
import com.example.demo.Entity.Productvariant;
import com.example.demo.Repository.CartRepository;
import com.example.demo.Repository.OrderItemsRepository;
import com.example.demo.Repository.OrdersRepository;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.Repository.ProductVariantRepository;

@Service
public class PaymentService {

    @Autowired
    CartRepository cartRepo;

    @Autowired
    OrdersRepository ordersRepo;

    @Autowired
    OrderItemsRepository orderItemsRepo;

    @Autowired
    PaymentRepository paymentRepo;
    
    @Autowired
    ProductVariantRepository productvariantRepo;

	/*
	 * public void placeOrder(String paymentMethod) {
	 * 
	 * int userId = 1; // later dynamic
	 * 
	 * // 🔥 1. GET CART FROM DB List<Cart> cartList =
	 * cartRepo.findByUserId(userId);
	 * 
	 * BigDecimal total = BigDecimal.ZERO;
	 * 
	 * for (Cart c : cartList) { BigDecimal itemTotal = c.getProductVariant()
	 * .getPrice() .multiply(BigDecimal.valueOf(c.getQuantity()));
	 * 
	 * total = total.add(itemTotal); } // 🔥 2. SAVE ORDER Orders order = new
	 * Orders(); order.setUserId(userId); order.setOrderDate(LocalDateTime.now());
	 * order.setTotalAmount(total.intValue()); order.setStatus("IN_PROCESS");
	 * 
	 * ordersRepo.save(order);
	 * 
	 * // 🔥 3. SAVE ORDER ITEMS for (Cart c : cartList) {
	 * 
	 * OrderItems item = new OrderItems();
	 * 
	 * item.setOrder(order);
	 * item.setVariantId(c.getProductVariant().getVariantId());
	 * item.setQuantity(c.getQuantity());
	 * item.setPrice(c.getProductVariant().getPrice());
	 * 
	 * orderItemsRepo.save(item);
	 * 
	 * // ✅ UPDATE CART (NOT DELETE) c.setStatus("ORDERED");
	 * c.setOrderId(order.getOrderId()); cartRepo.save(c); }
	 * 
	 * // 🔥 4. SAVE PAYMENT Payment payment = new Payment();
	 * 
	 * payment.setOrderId(order.getOrderId()); payment.setAmount(total);
	 * payment.setPaymentMethod(paymentMethod); payment.setPaymentStatus("SUCCESS");
	 * payment.setPaymentDate(LocalDateTime.now());
	 * 
	 * paymentRepo.save(payment); }
	 * 
	 **/
    
//    public void placeOrder(String paymentMethod) {
    public void placeOrder(String paymentMethod, Double amount) {
        int userId = 1;

        // 🔥 1. GET CART
        List<Cart> cartList = cartRepo.findByUserId(userId);

        // ❗ HANDLE EMPTY CART
        if (cartList.isEmpty()) {

        	Cart c = new Cart();
        	c.setUserId(userId);
        	c.setQuantity(2);

        	// 🔥 FETCH PRODUCT VARIANT FROM DB
        	Productvariant variant = productvariantRepo.findById(1).orElse(null);

        	c.setProductVariant(variant);

        	cartRepo.save(c);
            cartList = cartRepo.findByUserId(userId);
        }

        // 🔥 2. CALCULATE TOTAL
        BigDecimal total = BigDecimal.valueOf(amount);
		/*
		 * BigDecimal total = BigDecimal.ZERO;
		 * 
		 * for (Cart c : cartList) {
		 * 
		 * BigDecimal price = c.getProductVariant().getPrice();
		 * 
		 * // ❗ HANDLE NULL PRICE if (price == null) { price = BigDecimal.ZERO; }
		 * 
		 * BigDecimal itemTotal = price.multiply(BigDecimal.valueOf(c.getQuantity()));
		 * total = total.add(itemTotal); }
		 * 
		 */        // 🔥 3. SAVE ORDER
        Orders order = new Orders();
        order.setUserId(userId);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(total.intValue()); // keeping int as per your DB
        order.setStatus("IN_PROCESS");

        ordersRepo.save(order);

        // 🔥 4. SAVE ORDER ITEMS
        for (Cart c : cartList) {

            OrderItems item = new OrderItems();

            item.setOrder(order);
            item.setVariantId(c.getProductVariant().getVariantId());
            item.setQuantity(c.getQuantity());

            BigDecimal price = c.getProductVariant().getPrice();
            if (price == null) {
                price = BigDecimal.ZERO;
            }

            item.setPrice(price);

            orderItemsRepo.save(item);

            // ✅ UPDATE CART
            c.setStatus("ORDERED");
            c.setOrderId(order.getOrderId());
            cartRepo.save(c);
        }

        // 🔥 5. SAVE PAYMENT
        Payment payment = new Payment();

        payment.setOrderId(order.getOrderId());
        payment.setAmount(total);
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentStatus("SUCCESS");
        payment.setPaymentDate(LocalDateTime.now());

        paymentRepo.save(payment);

        System.out.println("Order placed successfully. Total = " + total);
    }
    
    
    public BigDecimal getCartTotal(int userId) {

        List<Cart> cartList = cartRepo.findByUserId(userId);

        BigDecimal total = BigDecimal.ZERO;

        for (Cart c : cartList) {

            if (c.getProductVariant() == null) continue;

            BigDecimal price = c.getProductVariant().getPrice();

            if (price == null) price = BigDecimal.ZERO;

            total = total.add(price.multiply(BigDecimal.valueOf(c.getQuantity())));
        }

        return total;
    }

}



