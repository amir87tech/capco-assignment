package com.example.capco.model;


import lombok.Data;

import java.util.List;

@Data
public class Cart {
    private  Client client;
    private List<CartItem> cartItemList;

}
