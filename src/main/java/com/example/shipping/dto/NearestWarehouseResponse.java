package com.example.shipping.dto;

import com.example.shipping.model.Location;

public class NearestWarehouseResponse {
    private String warehouseId;
    private Location warehouseLocation;

    public NearestWarehouseResponse() {}
    public NearestWarehouseResponse(String warehouseId, Location warehouseLocation) {
        this.warehouseId = warehouseId;
        this.warehouseLocation = warehouseLocation;
    }

    public String getWarehouseId() { return warehouseId; }
    public void setWarehouseId(String warehouseId) { this.warehouseId = warehouseId; }
    public Location getWarehouseLocation() { return warehouseLocation; }
    public void setWarehouseLocation(Location warehouseLocation) { this.warehouseLocation = warehouseLocation; }
}
