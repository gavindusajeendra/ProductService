package com.gusto.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "product")
public class Product {

    @Id
    private String id;

    /** Business key shared with inventory-service and order-service. */
    @Indexed(unique = true)
    private String skuCode;

    private String name;
    private String description;

    @Indexed
    private String category;

    private BigDecimal price;
    private BigDecimal oldPrice;

    /** Image key resolved by the frontend (e.g. "product_12.png"). */
    private String image;
}
