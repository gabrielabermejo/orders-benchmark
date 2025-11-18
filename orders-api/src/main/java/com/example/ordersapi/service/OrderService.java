package com.example.ordersapi.service;

import com.example.ordersapi.dto.OrderItemRequest;
import com.example.ordersapi.dto.OrderRequest;
import com.example.ordersapi.dto.OrderResponse;
import com.example.ordersapi.model.OrderEntity;
import com.example.ordersapi.model.OrderItemEntity;
import com.example.ordersapi.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderResponse createOrder(OrderRequest request) {
        // ID único para la orden
        String orderId = UUID.randomUUID().toString();

        // Calcular totalAmount = sum(price * quantity)
        BigDecimal totalAmount = request.getItems().stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calcular itemsCount = suma de quantities
        int itemsCount = request.getItems().stream()
                .mapToInt(OrderItemRequest::getQuantity)
                .sum();

        // Mapear a entidad OrderEntity
        OrderEntity order = new OrderEntity();
        order.setOrderId(orderId);
        order.setCustomerId(request.getCustomerId());
        order.setTotalAmount(totalAmount);
        order.setItemsCount(itemsCount);
        order.setCreatedAt(Instant.now());

        // Mapear items
        List<OrderItemEntity> items = request.getItems().stream()
                .map(i -> {
                    OrderItemEntity item = new OrderItemEntity();
                    item.setOrder(order);
                    item.setProductId(i.getProductId());
                    item.setQuantity(i.getQuantity());
                    item.setPrice(i.getPrice());
                    return item;
                })
                .collect(Collectors.toList());

        order.setItems(items);

        // Guardar en la base de datos (orders + order_items por cascada)
        orderRepository.save(order);

        // Devolver DTO de respuesta
        return new OrderResponse(orderId, totalAmount, itemsCount, order.getCreatedAt());
    }
}

