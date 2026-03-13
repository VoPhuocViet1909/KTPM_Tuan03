package com.example.demofactorymethodlogistics.transport;

import org.springframework.stereotype.Component;

@Component("truck")
public class Truck implements Transport {
    @Override
    public String deliver() {
        return "Delivery by Truck";
    }
}
