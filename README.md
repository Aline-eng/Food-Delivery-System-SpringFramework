# 🍕 Food Delivery System

A lightweight **Spring Framework** application demonstrating core Spring IoC/DI concepts with a food delivery order processing system.

---

## 📖 Project Overview

This project showcases fundamental Spring Framework principles including:
- **Dependency Injection (DI)** - Loose coupling through constructor injection
- **IoC Container** - Spring manages object lifecycle and creation
- **Bean Management** - Configuration of beans using annotations
- **Component Scanning** - Automatic bean discovery
- **Qualifier** - Selecting specific implementations

The system simulates a food delivery workflow where:
1. Customer places an order
2. Notification is sent to the customer
3. Delivery service delivers the food

---

## 🏗️ Architecture

### Design Pattern: Strategy Pattern
The project uses the **Strategy Pattern** with the `DeliveryService` interface, allowing runtime selection between delivery methods:
- **BikeDelivery** - Fast delivery for nearby locations
- **CarDelivery** - Standard delivery service

This enables **loose coupling** and easy swapping of implementations.

### Dependency Graph
```
Main
  ├── ApplicationContext (loads AppConfig)
  └── FoodOrderService
      ├── DeliveryService (bikeDelivery)
      └── NotificationService
```

---

## 📁 Project Structure

```
FoodDeliverySYS/
├── pom.xml                              # Maven configuration
├── README.md                            # This file
└── src/main/java/com/delivery/
    ├── AppConfig.java                   # Spring @Configuration class
    ├── Main.java                        # Application entry point
    ├── FoodOrder.java                   # Model class
    ├── FoodOrderService.java            # @Service - Business logic
    ├── DeliveryService.java             # Interface - Strategy pattern
    ├── BikeDelivery.java                # @Component - Implementation
    ├── CarDelivery.java                 # @Component - Implementation
    └── NotificationService.java         # @Component - Notification logic
```

---

## 🔧 Spring Concepts Applied

### 1. **@Configuration**
```java
@Configuration
@ComponentScan(basePackages = "com.delivery")
public class AppConfig { }
```
- Marks the class as a Spring configuration source
- `@ComponentScan` discovers all `@Component`, `@Service` beans

### 2. **@Bean**
```java
@Bean
public FoodOrder foodOrder() {
    return new FoodOrder("Aline", "Pizza");
}
```
- Creates a managed bean instance for `FoodOrder`
- Alternative to `@Component` for third-party or complex objects

### 3. **@Component**
```java
@Component("bikeDelivery")
public class BikeDelivery implements DeliveryService { }
```
- Generic stereotype for Spring-managed components
- Explicitly named for use with `@Qualifier`

### 4. **@Service**
```java
@Service
public class FoodOrderService { }
```
- Specialized `@Component` for business logic layer
- Semantically indicates service layer

### 5. **@Autowired & @Qualifier**
```java
@Autowired
public FoodOrderService(
    @Qualifier("bikeDelivery") DeliveryService deliveryService,
    NotificationService notificationService
) { }
```
- `@Autowired` - Enables dependency injection
- `@Qualifier` - Specifies which implementation to inject (resolves ambiguity)

### 6. **ApplicationContext**
```java
ApplicationContext context = 
    new AnnotationConfigApplicationContext(AppConfig.class);
```
- IoC Container that manages all beans
- Loads configuration and creates/manages object lifecycle

### 7. **Dependency Injection**
- **Constructor Injection** used in `FoodOrderService`
- Dependencies injected at object creation time
- Enables testing with mock objects

### 8. **Loose Coupling**
```java
public class FoodOrderService {
    private DeliveryService deliveryService;  // Interface, not implementation
}
```
- `FoodOrderService` depends on interface, not concrete classes
- Easy to swap `BikeDelivery` ↔ `CarDelivery` without code changes

---

## 🚀 How to Run

### Prerequisites
- **Java 21+**
- **Maven 3.6+**

### Steps

1. **Clone the repository**
   ```bash
   cd FoodDeliverySYS
   ```

2. **Build the project**
   ```bash
   mvn clean compile
   ```

3. **Run the application**
   ```bash
   mvn exec:java -Dexec.mainClass="com.delivery.Main"
   ```

### Expected Output
```
Aline ordered Pizza
Notification sent to Aline: Your order is on the way.
Bike Delivery: Delivery food to Aline
```

---

## 🔄 Workflow

```
1. Main.java
   ↓
2. Creates AnnotationConfigApplicationContext
   ↓
3. AppConfig scans com.delivery package
   ↓
4. Spring creates beans:
   - FoodOrder (from @Bean)
   - BikeDelivery (from @Component)
   - CarDelivery (from @Component)
   - NotificationService (from @Component)
   - FoodOrderService (from @Service)
   ↓
5. Injects dependencies into FoodOrderService:
   - Selects BikeDelivery via @Qualifier("bikeDelivery")
   - Injects NotificationService
   ↓
6. Main retrieves FoodOrderService & FoodOrder beans
   ↓
7. Executes placeOrder() method
   ↓
8. Output: Order placed, notification sent, delivery assigned
```

---

## 🎯 Key Components

### **FoodOrder.java** (Model)
Simple POJO representing a customer's food order with getter methods.

### **DeliveryService.java** (Interface)
Defines contract for delivery strategies:
```java
public interface DeliveryService {
    void deliver(String customerName);
}
```

### **BikeDelivery & CarDelivery** (Implementations)
Concrete implementations of delivery strategies with different delivery messages.

### **NotificationService.java** (Utility)
Sends notification messages to customers using Spring's `@Component`.

### **FoodOrderService.java** (Business Logic)
Orchestrates order placement:
- Places the order
- Sends notification
- Assigns delivery

### **AppConfig.java** (Configuration)
Central Spring configuration:
- Enables component scanning
- Defines FoodOrder bean

---

## 🔀 Extending the Project

### Add Email Notifications
```java
@Component
public class EmailNotificationService extends NotificationService { }
```

### Switch to Car Delivery
Change in `AppConfig`:
```java
@Qualifier("carDelivery")
DeliveryService deliveryService
```

### Add Restaurant Service
```java
@Service
public class RestaurantService { }
```

---

## 📚 Learning Resources

- [Spring Framework Documentation](https://spring.io/projects/spring-framework)
- [Spring IoC Container](https://docs.spring.io/spring-framework/reference/core/beans.html)
- [Strategy Pattern](https://refactoring.guru/design-patterns/strategy)

---

## ✅ Spring Concepts Checklist

- ✅ **@Component** - Generic stereotyped bean
- ✅ **@Service** - Business logic layer
- ✅ **@Bean** - Explicit bean creation
- ✅ **@Qualifier** - Bean selection resolution
- ✅ **ApplicationContext** - IoC container
- ✅ **Dependency Injection** - Constructor-based DI
- ✅ **IoC Container** - Spring manages lifecycle
- ✅ **Autowiring** - Automatic dependency resolution
- ✅ **Loose Coupling** - Interface-based design

---

## 📝 License

Open source - Free to use and modify

---

**Happy Learning! 🎓** Clean code, simple concepts, production-ready structure.
