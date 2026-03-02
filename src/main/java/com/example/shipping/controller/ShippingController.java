package com.example.shipping.controller;

import com.example.shipping.dto.CalculateRequest;
import com.example.shipping.dto.NearestWarehouseResponse;
import com.example.shipping.dto.ShippingChargeResponse;
import com.example.shipping.model.DeliverySpeed;
import com.example.shipping.model.Warehouse;
import com.example.shipping.service.ShippingService;
import com.example.shipping.service.WarehouseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/shipping-charge")
public class ShippingController {
    private final ShippingService shippingService;
    private final WarehouseService warehouseService;

    public ShippingController(ShippingService shippingService, WarehouseService warehouseService) {
        this.shippingService = shippingService;
        this.warehouseService = warehouseService;
    }

    @GetMapping
    public ResponseEntity<ShippingChargeResponse> shippingCharge(@RequestParam String warehouseId,
                                                                  @RequestParam String customerId,
                                                                  @RequestParam(defaultValue = "STANDARD") String deliverySpeed) {
        DeliverySpeed speed = DeliverySpeed.valueOf(deliverySpeed.toUpperCase());
        double charge = shippingService.calculateChargeForWarehouseAndCustomer(warehouseId, customerId, speed);
        return ResponseEntity.ok(new ShippingChargeResponse(charge));
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculate(@RequestBody CalculateRequest req) {
        DeliverySpeed speed = DeliverySpeed.valueOf(req.getDeliverySpeed().toUpperCase());
        Warehouse nearest = warehouseService.findNearestWarehouseForSeller(req.getSellerId(), req.getProductId());
        double charge = shippingService.calculateChargeForSellerAndCustomer(req.getSellerId(), req.getProductId(), req.getCustomerId(), speed);
        return ResponseEntity.ok(new Object() {
            public double shippingCharge = charge;
            public NearestWarehouseResponse nearestWarehouse = new NearestWarehouseResponse(nearest.getId(), nearest.getLocation());
        });
    }
}
