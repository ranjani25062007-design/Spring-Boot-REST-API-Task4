package com.cogniva.spring_boot_rest_api.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cogniva.spring_boot_rest_api.dto.OrderRequest;
import com.cogniva.spring_boot_rest_api.dto.OrderResponse;
import com.cogniva.spring_boot_rest_api.entity.PurchaseOrder;
import com.cogniva.spring_boot_rest_api.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/orders")
public class PurchaseOrderController {
    private final PurchaseOrderService orderService;
    public PurchaseOrderController(PurchaseOrderService orderService) { this.orderService = orderService; }

    @GetMapping
    public List<OrderResponse> getAll(@RequestParam(required = false) Long customerId) {
        List<PurchaseOrder> orders = customerId == null ? orderService.getAll() : orderService.getForCustomer(customerId);
        return orders.stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public OrderResponse getById(@PathVariable Long id) { return toResponse(orderService.getById(id)); }

    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(orderService.create(request)));
    }

    @PutMapping("/{id}")
    public OrderResponse update(@PathVariable Long id, @Valid @RequestBody OrderRequest request) {
        return toResponse(orderService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private OrderResponse toResponse(PurchaseOrder order) {
        return new OrderResponse(order.getId(), order.getProductName(), order.getQuantity(), order.getAmount(),
                order.getCreatedAt(), order.getCustomer().getId(), order.getCustomer().getName());
    }
}
