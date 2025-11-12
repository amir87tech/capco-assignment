package com.example.capco.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IndividualClient extends Client {
    private String firstName;
    private String lastName;
}
