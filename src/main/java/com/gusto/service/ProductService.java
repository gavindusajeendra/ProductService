package com.gusto.service;

import com.gusto.dto.ProductRequest;
import com.gusto.dto.ProductResponse;
import com.gusto.exception.ProductNotFoundException;
import com.gusto.model.Product;
import com.gusto.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

//    public ProductResponse createProduct(ProductRequest productRequest){
//        Product product = Product.builder()
//                .name(productRequest.name())
//                .description(productRequest.description())
//                .price(productRequest.price())
//                .build();
//        productRepository.save(product);
//        log.info("product created successfully");
//        return new ProductResponse(product.getId(),product.getName(),product.getDescription(),product.getPrice());
//    }


    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(product -> new ProductResponse(product.getId(),product.getName(),product.getDescription(),product.getPrice()))
                .toList();
    }

    public List<ProductResponse> getProducts(String category, String query){
        boolean hasCategory = StringUtils.hasText(category);
        boolean hasQuery = StringUtils.hasText(query);

        List<Product> products;
        if (hasCategory && hasQuery) {
            products = productRepository.findByCategoryIgnoreCaseAndNameContainingIgnoreCase(category.trim(), query.trim());
        } else if (hasCategory) {
            products = productRepository.findByCategoryIgnoreCase(category.trim());
        } else if (hasQuery) {
            products = productRepository.findByNameContainingIgnoreCase(query.trim());
        } else {
            products = productRepository.findAll();
        }
        return products.stream().map(this::toResponse).toList();
    }

    public ProductResponse getById(String id){
        return productRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ProductNotFoundException("Product not found: " + id));
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(p.getId(), p.getSkuCode(), p.getName(), p.getDescription(),
                p.getCategory(), p.getPrice(), p.getOldPrice(), p.getImage());
    }

}
