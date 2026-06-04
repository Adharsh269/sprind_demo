package com.tobi.SpringDemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    private int p_id;
    private String p_name;
    private int p_price;
}
