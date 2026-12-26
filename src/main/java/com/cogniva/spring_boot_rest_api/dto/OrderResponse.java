package com.cogniva.spring_boot_rest_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(Long id, String productName, Integer quantity, BigDecimal amount,
                            LocalDateTime createdAt, Long customerId, String customerName) { }
