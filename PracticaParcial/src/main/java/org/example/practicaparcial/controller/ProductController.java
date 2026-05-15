package org.example.practicaparcial.controller;

import lombok.RequiredArgsConstructor;
import org.example.practicaparcial.domain.dto.request.GetProductRequest;
import org.example.practicaparcial.domain.dto.response.ProductResponse;
import org.example.practicaparcial.domain.enums.Category;
import org.example.practicaparcial.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/")
    public ResponseEntity<List<ProductResponse>> getProducts(
            @RequestParam() Category category,
            @RequestParam() Boolean available
    ) {

      return ResponseEntity.ok(productService.getProductByCategoryAndAvailable(new GetProductRequest(category, available)));
    }

}
