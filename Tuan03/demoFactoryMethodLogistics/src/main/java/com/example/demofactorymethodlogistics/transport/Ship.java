package com.example.demofactorymethodlogistics.transport;

import org.springframework.stereotype.Component;

@Component("ship")
public class Ship implements Transport {
    @Override
    public String deliver() {
        return "Delivery by Ship";
    }
}
