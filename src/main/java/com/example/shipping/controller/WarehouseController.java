package com.example.shipping.controller;

import com.example.shipping.dto.NearestWarehouseResponse;
import com.example.shipping.model.Warehouse;
import com.example.shipping.service.WarehouseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/warehouse")
public class WarehouseController {
    private final WarehouseService service;

    public WarehouseController(WarehouseService service) { this.service = service; }

    @GetMapping("/nearest")
    public NearestWarehouseResponse nearest(@RequestParam String sellerId, @RequestParam String productId) {
        Warehouse w = service.findNearestWarehouseForSeller(sellerId, productId);
        return new NearestWarehouseResponse(w.getId(), w.getLocation());
    }
}
