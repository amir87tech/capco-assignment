package com.example.capco.model;

import java.math.BigDecimal;
import java.util.Map;

public class MidRangePhones extends Product {
    public MidRangePhones(String name, BigDecimal price, Map<PriceTier, BigDecimal> priceMap) {
        super(name, price, priceMap);
    }
}
