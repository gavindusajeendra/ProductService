package com.gusto.controller;

import com.gusto.dto.ProductRequest;
import com.gusto.dto.ProductResponse;
import com.gusto.model.Product;
import com.gusto.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {


    private final ProductService productService;


    @Operation(summary = "List products, optionally filtered by category and/or name search")
    @GetMapping
    public List<ProductResponse> getProducts(@RequestParam (required = false) String category, @RequestParam(name = "q", required = false) String query) {
        return productService.getProducts(category, query);
    }

    @Operation(summary = "Get a product by ID")
    @GetMapping("/{id}")
    public ProductResponse getByID(@PathVariable String id){
        return productService.getById(id);
    }



    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@RequestBody ProductRequest productRequest){

        return productService.createProduct(productRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getAllProducts(){
//        try{
//            Thread.sleep(5000);
//        }catch(InterruptedException e){
//            throw new RuntimeException(e);
//        }
        return productService.getAllProducts();
    }
}
