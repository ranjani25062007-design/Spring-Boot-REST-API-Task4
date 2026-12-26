package com.cogniva.spring_boot_rest_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cogniva.spring_boot_rest_api.dto.OrderRequest;
import com.cogniva.spring_boot_rest_api.entity.Customer;
import com.cogniva.spring_boot_rest_api.entity.PurchaseOrder;
import com.cogniva.spring_boot_rest_api.exception.ResourceNotFoundException;
import com.cogniva.spring_boot_rest_api.repository.CustomerRepository;
import com.cogniva.spring_boot_rest_api.repository.PurchaseOrderRepository;

@Service
@Transactional
public class PurchaseOrderService {
    private final PurchaseOrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public PurchaseOrderService(PurchaseOrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public List<PurchaseOrder> getAll() { return orderRepository.findAllWithCustomer(); }

    @Transactional(readOnly = true)
    public PurchaseOrder getById(Long id) {
        return orderRepository.findByIdWithCustomer(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<PurchaseOrder> getForCustomer(Long customerId) {
        if (!customerRepository.existsById(customerId))
            throw new ResourceNotFoundException("Customer not found with id: " + customerId);
        return orderRepository.findOrdersForCustomer(customerId);
    }

    public PurchaseOrder create(OrderRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + request.customerId()));
        PurchaseOrder order = new PurchaseOrder();
        applyRequest(order, request, customer);
        return orderRepository.save(order);
    }

    public PurchaseOrder update(Long id, OrderRequest request) {
        PurchaseOrder order = getById(id);
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + request.customerId()));
        applyRequest(order, request, customer);
        return orderRepository.save(order);
    }

    public void delete(Long id) { orderRepository.delete(getById(id)); }

    private void applyRequest(PurchaseOrder order, OrderRequest request, Customer customer) {
        order.setProductName(request.productName());
        order.setQuantity(request.quantity());
        order.setAmount(request.amount());
        order.setCustomer(customer);
    }
}
