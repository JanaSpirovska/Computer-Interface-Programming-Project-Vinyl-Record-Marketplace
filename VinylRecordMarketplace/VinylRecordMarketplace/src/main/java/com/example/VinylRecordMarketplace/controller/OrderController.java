package com.example.VinylRecordMarketplace.controller;

import com.example.VinylRecordMarketplace.entity.Listing;
import com.example.VinylRecordMarketplace.entity.Order;
import com.example.VinylRecordMarketplace.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/listings/{id}/orders")
    public ResponseEntity<Order> placeOrder(
            @PathVariable("id") Long listingId, @RequestBody Order orderRequest) {

        Order savedOrder = orderService.createOrder(listingId, orderRequest);

        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }

    @GetMapping("/orders")
    public ResponseEntity<Page<Order>> getAllOrders(Pageable pageable) {

        if (pageable.getPageSize() > 100) {
            pageable = Pageable.ofSize(100)
                    .withPage(pageable.getPageNumber());
        }

        return ResponseEntity.ok(orderService.getAllOrders(pageable));
    }

    @PostMapping("/{listingId}")
    public ResponseEntity<Order> createOrder(@PathVariable Long listingId, @Valid @RequestBody Order order) {
       Order createdOrder = orderService.createOrder(listingId, order);
       return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id, @Valid @RequestBody Order updatedOrder) {
       Order order = orderService.updateOrder(id, updatedOrder);
       return ResponseEntity.ok(order);
    }

    @PatchMapping("/orders/{id}/ship")
    public ResponseEntity<Order> shipOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.shipOrder(id));
    }

    @DeleteMapping("/id")
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }

    @GetMapping("/buyer/{buyerId}")
    public ResponseEntity<Page<Order>> getOrdersByBuyer(@PathVariable Long buyerId,
            Pageable pageable) {

        return ResponseEntity.ok(orderService.getOrdersByBuyer(buyerId, pageable));
    }


}
