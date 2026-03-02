package com.example.shipping.service;

import com.example.shipping.model.*;
import com.example.shipping.repository.InMemoryDataStore;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ShippingService {
    private final InMemoryDataStore store;

    public ShippingService(InMemoryDataStore store) { this.store = store; }

    public double calculateChargeForWarehouseAndCustomer(String warehouseId, String customerId, DeliverySpeed speed) {
        Warehouse warehouse = store.getWarehouse(warehouseId).orElseThrow(() -> new IllegalArgumentException("Warehouse not found"));
        Customer customer = store.getCustomer(customerId).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        // Choose a default product weight if not provided: assume 1kg for per-item charge calculation.
        double weightKg = 1.0;
        double distance = Haversine.distance(warehouse.getLocation().getLat(), warehouse.getLocation().getLng(),
                customer.getLocation().getLat(), customer.getLocation().getLng());
        double ratePerKmPerKg = rateForDistance(distance);
        double baseShipping = ratePerKmPerKg * distance * weightKg;
        double courier = 10.0; // standard courier charge
        double expressExtra = 0.0;
        if (speed == DeliverySpeed.EXPRESS) {
            expressExtra = 1.2 * weightKg;
        }
        double total = baseShipping + courier + expressExtra;
        return round(total, 2);
    }

    public double calculateChargeForSellerAndCustomer(String sellerId, String productId, String customerId, DeliverySpeed speed) {
        Product product = store.getProduct(productId).orElseThrow(() -> new IllegalArgumentException("Product not found"));
        Warehouse nearest = store.getAllWarehouses().stream()
                .min((a, b) -> Double.compare(
                        Haversine.distance(store.getSeller(sellerId).orElseThrow(() -> new IllegalArgumentException("Seller not found")).getLocation().getLat(), store.getSeller(sellerId).get().getLocation().getLng(), a.getLocation().getLat(), a.getLocation().getLng()),
                        Haversine.distance(store.getSeller(sellerId).get().getLocation().getLat(), store.getSeller(sellerId).get().getLocation().getLng(), b.getLocation().getLat(), b.getLocation().getLng())
                ))
                .orElseThrow(() -> new IllegalStateException("No warehouses"));

        double distance = Haversine.distance(nearest.getLocation().getLat(), nearest.getLocation().getLng(),
                store.getCustomer(customerId).orElseThrow(() -> new IllegalArgumentException("Customer not found")).getLocation().getLat(),
                store.getCustomer(customerId).get().getLocation().getLng());

        double rate = rateForDistance(distance);
        double base = rate * distance * product.getWeightKg();
        double courier = 10.0;
        double expressExtra = speed == DeliverySpeed.EXPRESS ? 1.2 * product.getWeightKg() : 0.0;
        return round(base + courier + expressExtra, 2);
    }

    private double rateForDistance(double km) {
        if (km >= 500) return 1.0; // Aeroplane
        if (km >= 100) return 2.0; // Truck
        return 3.0; // Mini Van
    }

    private double round(double val, int places) {
        if (places < 0) throw new IllegalArgumentException();
        BigDecimal bd = BigDecimal.valueOf(val);
        bd = bd.setScale(places, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
