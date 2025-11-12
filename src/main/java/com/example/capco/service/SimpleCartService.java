package com.example.capco.service;

import com.example.capco.model.Cart;
import com.example.capco.model.PriceTier;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.Objects;

@Slf4j
public class SimpleCartService implements  CartService {

    @Override
    public BigDecimal calculateCartTotal(Cart cart)
    {
        if(Objects.isNull(cart) || cart.getCartItemList().isEmpty()) {
            return BigDecimal.valueOf(0);
        }
        if(Objects.isNull(cart.getClient())) {
            throw new RuntimeException("Invalid cart- no client details found");
        }
        PriceTier priceTier = cart.getClient().getPriceTier();
        log.info("Client priceTier:{}",cart.getClient().getPriceTier());

        BigDecimal totalSum = cart.getCartItemList()
                .stream()
                .peek(s-> {
                 log.info("product: {} quantity: {} ,price: {} ",s.getProduct().getName(),s.getQuantity(),s.getProduct().findPrice(priceTier));
                })
                .map(s -> s.getProduct().findPrice(priceTier).multiply(BigDecimal.valueOf(s.getQuantity())))
                .reduce(BigDecimal.valueOf(0), BigDecimal::add);
               log.info("totalPrice: {} ",totalSum.longValue());

        return totalSum;
    }
}
