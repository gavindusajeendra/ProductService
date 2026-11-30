package com.gusto.dto;

import java.math.BigDecimal;

public record ProductResponse(
        String id,
        String skuCode,
        String name,
        String description,
        String category,
        BigDecimal price,
        BigDecimal oldPrice,
        String image) {
}
