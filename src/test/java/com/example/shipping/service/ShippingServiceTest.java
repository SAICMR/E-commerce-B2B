package com.example.shipping.service;

import com.example.shipping.model.DeliverySpeed;
import com.example.shipping.repository.InMemoryDataStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ShippingServiceTest {
    private ShippingService service;

    @BeforeEach
    public void setup() {
        InMemoryDataStore store = new InMemoryDataStore();
        store.init();
        service = new ShippingService(store);
    }

    @Test
    public void testCalculateChargeSimple() {
        // Using sample warehouse 789 and customer cust-123
        double charge = service.calculateChargeForWarehouseAndCustomer("789", "cust-123", DeliverySpeed.STANDARD);
        assertTrue(charge > 0);
    }
}
