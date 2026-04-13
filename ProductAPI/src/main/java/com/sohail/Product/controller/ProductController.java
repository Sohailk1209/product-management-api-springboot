package com.sohail.Product.controller;

import com.sohail.Product.dto.ProductDTO;
import com.sohail.Product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/product")
public class ProductController
{
    private final ProductService productService;

    @RequestMapping(value = "/message")
    public ResponseEntity<String> getMessage()
    {
        return ResponseEntity.ok("You are using Product APIs created by SOHAIL KHAN");
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(productDTO));
    }

    @GetMapping("/allProduct")
    public ResponseEntity<List<ProductDTO>> getAllProduct()
    {
        return ResponseEntity.ok(productService.getAllProduct());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ProductDTO> findById(@PathVariable Long id)
    {
        Optional<ProductDTO> productDTO = productService.findById(id);
        return productDTO
                .map(productDTO1 -> ResponseEntity.ok(productDTO1))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Boolean> deleteById(@PathVariable Long id)
    {
        boolean deleted = productService.deleteById(id);
        if(!deleted) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(false);
        return ResponseEntity.ok(true);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ProductDTO> updateById(@PathVariable Long id , @RequestBody ProductDTO productDTO)
    {
        ProductDTO updateProductDTO = productService.updateById(id , productDTO);
        return ResponseEntity.ok(updateProductDTO);
    }

    @PatchMapping(value = "/{id}")
    public ResponseEntity<ProductDTO> updatePartialEmployeeById (@PathVariable Long id , @RequestBody Map<String , Object> updates)
    {
        ProductDTO productDTO = productService.updatePartialEmployeeById(id , updates);
        if(productDTO == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        return ResponseEntity.ok(productDTO);
    }
}
