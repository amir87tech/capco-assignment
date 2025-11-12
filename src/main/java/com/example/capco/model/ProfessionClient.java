package com.example.capco.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProfessionClient extends Client {
    private String companyName;
    private String vatNumber;
    private String registrationNumber;
    private long annualRevenue;

}
