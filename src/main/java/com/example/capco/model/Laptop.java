package com.example.capco.model;

import lombok.*;

import java.math.BigDecimal;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class Laptop extends Product {
    public Laptop(String name, BigDecimal price, Map<PriceTier, BigDecimal> priceMap) {
        super(name, price, priceMap);
    }
}
