package com.example.shipping.dto;

public class CalculateRequest {
    private String sellerId;
    private String customerId;
    private String deliverySpeed;
    private String productId;

    public String getSellerId() { return sellerId; }
    public void setSellerId(String sellerId) { this.sellerId = sellerId; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getDeliverySpeed() { return deliverySpeed; }
    public void setDeliverySpeed(String deliverySpeed) { this.deliverySpeed = deliverySpeed; }
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
}
