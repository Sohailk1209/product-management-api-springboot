package com.sohail.Product.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ProductDTO
{
    private long id;
    private String name;
    private String price;
    private LocalDate dateOfPurchase;
}
