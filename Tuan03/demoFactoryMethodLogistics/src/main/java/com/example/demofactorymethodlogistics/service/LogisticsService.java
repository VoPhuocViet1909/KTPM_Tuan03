package com.example.demofactorymethodlogistics.service;

import com.example.demofactorymethodlogistics.transport.Transport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class LogisticsService {
    private final Map<String, Transport> transportMap;

    @Autowired
    public LogisticsService(Map<String, Transport> transportMap) {
        this.transportMap = transportMap;
    }

    public String executeDelivery(String type) {
        Transport transport = transportMap.get(type.toLowerCase());
        if (transport == null) {
            throw new IllegalArgumentException("Unknown transport type: " + type);
        }
        return transport.deliver();
    }
}