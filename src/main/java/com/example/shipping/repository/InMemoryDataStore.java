package com.example.shipping.repository;

import com.example.shipping.model.*;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.*;

@Component
public class InMemoryDataStore {
    private final Map<String, Customer> customers = new HashMap<>();
    private final Map<String, Seller> sellers = new HashMap<>();
    private final Map<String, Product> products = new HashMap<>();
    private final Map<String, Warehouse> warehouses = new HashMap<>();

    @PostConstruct
    public void init() {
        // Warehouses
        Warehouse w1 = new Warehouse("789", "BLR_Warehouse", new Location(12.99999, 37.923273));
        Warehouse w2 = new Warehouse("790", "MUMB_Warehouse", new Location(11.99999, 27.923273));
        warehouses.put(w1.getId(), w1);
        warehouses.put(w2.getId(), w2);

        // Customers
        Customer c1 = new Customer("cust-123", "Shree Kirana Store", "9847xxxxxx", new Location(11.232, 23.445495));
        Customer c2 = new Customer("cust-124", "Andheri Mini Mart", "9101xxxxxx", new Location(17.232, 33.445495));
        customers.put(c1.getId(), c1);
        customers.put(c2.getId(), c2);

        // Sellers
        Seller s1 = new Seller("seller-1", "Nestle Seller", new Location(12.5, 36.0));
        Seller s2 = new Seller("seller-2", "Rice Seller", new Location(10.0, 28.0));
        sellers.put(s1.getId(), s1);
        sellers.put(s2.getId(), s2);

        // Products
        Product p1 = new Product("p-1", "Maggie 500g", 10.0, 0.5, "10x10x10");
        Product p2 = new Product("p-2", "Rice 10Kg", 500.0, 10.0, "1000x800x500");
        Product p3 = new Product("p-3", "Sugar 25Kg", 700.0, 25.0, "1000x900x600");
        products.put(p1.getId(), p1);
        products.put(p2.getId(), p2);
        products.put(p3.getId(), p3);
    }

    public Optional<Customer> getCustomer(String id) { return Optional.ofNullable(customers.get(id)); }
    public Optional<Seller> getSeller(String id) { return Optional.ofNullable(sellers.get(id)); }
    public Optional<Product> getProduct(String id) { return Optional.ofNullable(products.get(id)); }
    public Optional<Warehouse> getWarehouse(String id) { return Optional.ofNullable(warehouses.get(id)); }
    public Collection<Warehouse> getAllWarehouses() { return warehouses.values(); }
}
