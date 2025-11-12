package com.example.capco.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {


    private Product product;
    private Map<PriceTier, BigDecimal> priceMap;

    @BeforeEach
    void setup() {
        priceMap = new EnumMap<>(PriceTier.class);
        priceMap.put(PriceTier.INDIVIDUAL, BigDecimal.valueOf(1200));
        priceMap.put(PriceTier.PROFESSIONAL_HIGH, BigDecimal.valueOf(900));
        priceMap.put(PriceTier.PROFESSIONAL_LOW, BigDecimal.valueOf(1000));

        product = new Laptop();
        product.setName("MacBookLaptop");
        product.setPrice(BigDecimal.valueOf(1200));
        product.setPriceMap(priceMap);
    }


    @Test
    void givenNullPriceMap_whenFindPrice_thenReturnBasePrice() {
        product.setPriceMap(null);
        RuntimeException runtimeException = assertThrows(RuntimeException.class, () -> product.findPrice(PriceTier.PROFESSIONAL_HIGH));
        Assertions.assertTrue("Invalid product configuration".equals(runtimeException.getMessage()));
    }

    @Test
    void givenEmptyPriceMap_whenFindPrice_thenReturnBasePrice() {
        product.setPriceMap(new HashMap<>());
        RuntimeException runtimeException = assertThrows(RuntimeException.class, () -> product.findPrice(PriceTier.PROFESSIONAL_HIGH));
        Assertions.assertTrue("Invalid product configuration".equals(runtimeException.getMessage()));
    }

    @Test
    void givenPriceTierPresentInMap_whenFindPrice_thenReturnMappedPrice() {
        BigDecimal result = product.findPrice(PriceTier.PROFESSIONAL_LOW);
        Assertions.assertEquals(BigDecimal.valueOf(1000), result);
    }

    @Test
    void givenPriceTierIndividualPresentInMap_whenFindPrice_thenReturnMappedPrice() {
        BigDecimal result = product.findPrice(PriceTier.INDIVIDUAL);
        Assertions.assertEquals(BigDecimal.valueOf(1200), result);
    }


}