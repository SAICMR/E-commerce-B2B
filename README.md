# Shipping Estimator

Simple Spring Boot application that estimates shipping charges for a B2B marketplace.

Quick start

1. Build (recommended - use the included Maven Wrapper):

```bash
./mvnw -U -DskipTests=false package
```

On Windows PowerShell:

```powershell
.\mvnw -U -DskipTests=false package
```

Alternative (if you have system Maven installed):

```bash
mvn -U -DskipTests=false package
```

2. Run

Using the wrapper (recommended):

```bash
./mvnw spring-boot:run
```

Windows PowerShell:

```powershell
.\mvnw spring-boot:run
```

Or run the packaged jar directly:

```bash
java -jar target/shipping-estimator-0.0.1-SNAPSHOT.jar
```

3. Endpoints:

- GET `/api/v1/warehouse/nearest?sellerId={}&productId={}`
- GET `/api/v1/shipping-charge?warehouseId={}&customerId={}&deliverySpeed=standard|express`
- POST `/api/v1/shipping-charge/calculate` JSON body `{ "sellerId":..., "customerId":..., "deliverySpeed":"express" }`
