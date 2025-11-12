package com.example.capco.service;

import com.example.capco.model.Cart;

import java.math.BigDecimal;

public interface CartService {

    public BigDecimal calculateCartTotal(Cart cart);

}
