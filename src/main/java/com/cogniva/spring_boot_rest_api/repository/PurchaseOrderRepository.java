package com.cogniva.spring_boot_rest_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cogniva.spring_boot_rest_api.entity.PurchaseOrder;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    @Query("select o from PurchaseOrder o join fetch o.customer where o.id = :id")
    Optional<PurchaseOrder> findByIdWithCustomer(@Param("id") Long id);

    @Query("select o from PurchaseOrder o join fetch o.customer order by o.createdAt desc")
    List<PurchaseOrder> findAllWithCustomer();

    @Query("select o from PurchaseOrder o join fetch o.customer where o.customer.id = :customerId order by o.createdAt desc")
    List<PurchaseOrder> findOrdersForCustomer(@Param("customerId") Long customerId);
}
