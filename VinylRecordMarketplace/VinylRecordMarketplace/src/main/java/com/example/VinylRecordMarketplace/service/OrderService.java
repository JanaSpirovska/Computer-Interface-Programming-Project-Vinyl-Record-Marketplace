package com.example.VinylRecordMarketplace.service;

import com.example.VinylRecordMarketplace.entity.Listing;
import com.example.VinylRecordMarketplace.entity.Order;
import com.example.VinylRecordMarketplace.enums.ShippingStatus;
import com.example.VinylRecordMarketplace.exception.ConflictException;
import com.example.VinylRecordMarketplace.exception.ResourceNotFoundException;
import com.example.VinylRecordMarketplace.repository.ListingRepository;
import com.example.VinylRecordMarketplace.repository.OrderRepository;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.VinylRecordMarketplace.enums.ListingStatus;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ListingRepository listingRepository;

    @Autowired
    private ListingService listingService;

    @Autowired
    private AuditLogService auditLogService;

    public Page<Order> getAllOrders(Pageable pageable) {
        return orderRepository.findByDeletedAtIsNull(pageable);
    }

    public Order getOrderById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (order.getDeletedAt() != null) {
            throw new ResourceNotFoundException("Order is deleted");
        }

        return order;
    }

    @Transactional
    public Order createOrder(Long listingId, Order order) {

        Listing listing = listingService.getListingById(listingId);

        if (listing.getStatus() == ListingStatus.SOLD) {
            throw new ConflictException("Listing already sold");
        }

        order.setListing(listing);
        listing.setOrder(order);

        order.setOrderDate(LocalDateTime.now());
        order.setShippingStatus(ShippingStatus.PENDING);

        listing.setStatus(ListingStatus.SOLD);

        listingRepository.save(listing);

        Order savedOrder = orderRepository.save(order);

        auditLogService.log(
                "PURCHASE",
                "LISTING",
                listing.getId()
        );

        return savedOrder;
    }

    public Order updateOrder(Long id, Order updatedOrder) {

        Order order = getOrderById(id);

        order.setBuyerId(updatedOrder.getBuyerId());
        order.setOrderDate(updatedOrder.getOrderDate());
        order.setShippingStatus(updatedOrder.getShippingStatus());

        Order savedOrder = orderRepository.save(order);

        auditLogService.log(
                "UPDATE",
                "ORDER",
                savedOrder.getId()
        );

        return savedOrder;
    }

    public void deleteOrder(Long id) {

        Order order = getOrderById(id);

        order.setDeletedAt(LocalDateTime.now());
        orderRepository.save(order);

        auditLogService.log(
                "DELETE",
                "ORDER",
                order.getId()
        );
    }

    @Transactional
    public Order shipOrder(Long id) {

        Order order = getOrderById(id);

        order.setShippingStatus(ShippingStatus.SHIPPED);

        Order savedOrder = orderRepository.save(order);

        auditLogService.log(
                "SHIP",
                "ORDER",
                savedOrder.getId()
        );

        return savedOrder;
    }

    public Page<Order> getOrdersByBuyer(Long buyerId, Pageable pageable) {
        return orderRepository.findByBuyerIdAndDeletedAtIsNull(buyerId, pageable);
    }
}
