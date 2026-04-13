package com.sohail.Product.service;

import com.sohail.Product.dto.ProductDTO;
import com.sohail.Product.entity.Product;
import com.sohail.Product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.lang.reflect.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService
{
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public ProductDTO createProduct(ProductDTO productDTO)
    {
        Product productToBeAdded = modelMapper.map(productDTO , Product.class);
        productToBeAdded.setDateOfPurchase(LocalDate.now());
        Product added = productRepository.save(productToBeAdded);
        return modelMapper.map(added , ProductDTO.class);
    }

    public List<ProductDTO> getAllProduct()
    {
        List<Product> products = productRepository.findAll();

        return products
                .stream()
                .map(product -> modelMapper.map(product , ProductDTO.class))
                .toList();
    }

    private boolean isProductExists(Long id)  {return productRepository.existsById(id);}

    public Optional<ProductDTO> findById(Long id)
    {
        Optional<Product> existingProduct = productRepository.findById(id);
        return existingProduct.map(existingProduct1 -> modelMapper.map(existingProduct1 , ProductDTO.class));
    }

    public Boolean deleteById(Long id)
    {
        if(!isProductExists(id)) return false;
        productRepository.deleteById(id);
        return true;
    }

    public ProductDTO updateById(Long id , ProductDTO productDTO)
    {
        productDTO.setDateOfPurchase(LocalDate.now());
        if(isProductExists(id))
        {
            Product productToBeUpdated = modelMapper.map(productDTO , Product.class);
            productToBeUpdated.setId(id);
            Product updatedProduct = productRepository.save(productToBeUpdated);
            return modelMapper.map(updatedProduct , ProductDTO.class);
        }
       return modelMapper.map(productRepository.save(modelMapper.map(productDTO , Product.class)) , ProductDTO.class);
    }

    public ProductDTO updatePartialEmployeeById(Long id , Map<String , Object> updates)
    {
        Product product = productRepository.findById(id).orElse(null);
        if(product == null) return null;

        updates.forEach((field , value) -> {
                    try {
                        Field fieldToBeUpdated = product.getClass().getDeclaredField(field);
                        fieldToBeUpdated.setAccessible(true); // allow private access
                        fieldToBeUpdated.set(product, value); // set new value
                    } catch (Exception e) {
                        throw new RuntimeException("Error updating field: " + field, e);
                    }
        }
        );
        return modelMapper.map(productRepository.save(product) , ProductDTO.class);
    }
}
