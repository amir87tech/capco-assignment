package com.example.capco.model;

import java.math.BigDecimal;
import java.util.Map;


public class HighEndPhones extends Product {
    public HighEndPhones(String name, BigDecimal price, Map<PriceTier, BigDecimal> priceMap) {
        super(name, price, priceMap);
    }
}
