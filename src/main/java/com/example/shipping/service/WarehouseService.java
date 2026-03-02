package com.example.shipping.service;

import com.example.shipping.model.*;
import com.example.shipping.repository.InMemoryDataStore;
import org.springframework.stereotype.Service;

import java.util.Comparator;

@Service
public class WarehouseService {
    private final InMemoryDataStore store;

    public WarehouseService(InMemoryDataStore store) { this.store = store; }

    public Warehouse findNearestWarehouseForSeller(String sellerId, String productId) {
        Seller seller = store.getSeller(sellerId).orElseThrow(() -> new IllegalArgumentException("Seller not found"));
        // For now productId isn't used to filter warehouse; could be used for stock logic.
        return store.getAllWarehouses().stream()
                .min(Comparator.comparingDouble(w -> distanceKm(seller.getLocation(), w.getLocation())))
                .orElseThrow(() -> new IllegalStateException("No warehouses available"));
    }

    private double distanceKm(Location a, Location b) {
        return Haversine.distance(a.getLat(), a.getLng(), b.getLat(), b.getLng());
    }
}
