package com.example.capco.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private String name;
    private BigDecimal price;
    private Map<PriceTier,BigDecimal> priceMap;

    public BigDecimal findPrice(PriceTier priceTier)
    { if (priceTier.equals(PriceTier.INDIVIDUAL)) {
        return price;
    }
    if(Objects.isNull(priceMap) || Objects.isNull(priceMap.get(priceTier))) {
        throw new RuntimeException("Invalid product configuration");
    }
      return priceMap.get(priceTier);
    }
}
