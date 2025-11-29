package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class OrdersProductsPaymentsJoin {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(new Product(1, "Widget", 10.0), new Product(2, "Gadget", 25.0));
        List<Order> orders = Arrays.asList(new Order(100, 1, 20.0), new Order(101, 2, 25.0));
        List<Payment> payments = Arrays.asList(new Payment(100, "PAID"), new Payment(101, "PENDING"));

        Map<Integer, Product> productMap = products.stream().collect(Collectors.toMap(Product::getProductId, p -> p));
        Map<Integer, Payment> paymentMap = payments.stream().collect(Collectors.toMap(Payment::getOrderId, p -> p));

        List<OrderDTO> result = orders.stream()
                .map(o -> new OrderDTO(o.getOrderId(), productMap.get(o.getProductId()).getName(), o.getAmount()))
                .collect(Collectors.toList());

        System.out.println("OrderDTOs: " + result);

        List<OrderFullDTO> full = orders.stream()
                .map(o -> new OrderFullDTO(o.getOrderId(), productMap.get(o.getProductId()).getName(), o.getAmount(), paymentMap.get(o.getOrderId()).getStatus()))
                .collect(Collectors.toList());

        System.out.println("OrderFullDTOs: " + full);

        Map<Integer, Double> revenue = orders.stream()
                .collect(Collectors.groupingBy(Order::getProductId, Collectors.summingDouble(Order::getAmount)));
        System.out.println("Revenue by productId: " + revenue);

        Map<Product, List<Order>> ordersByProduct = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> productMap.get(o.getProductId()),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream().sorted(Comparator.comparing(Order::getAmount).reversed()).collect(Collectors.toList())
                        )
                ));
        System.out.println("Product -> orders sorted desc by amount: " + ordersByProduct);
    }

    static class Order {
        private final int orderId;
        private final int productId;
        private final double amount;
        public Order(int orderId, int productId, double amount) { this.orderId = orderId; this.productId = productId; this.amount = amount; }
        public int getOrderId() { return orderId; }
        public int getProductId() { return productId; }
        public double getAmount() { return amount; }
        @Override public String toString() { return "Order{" + orderId + ",p=" + productId + ",a=" + amount + '}'; }
    }

    static class Product {
        private final int productId;
        private final String name;
        private final double price;
        public Product(int productId, String name, double price) { this.productId = productId; this.name = name; this.price = price; }
        public int getProductId() { return productId; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        @Override public String toString() { return "Product{" + productId + "," + name + '}'; }
    }

    static class Payment {
        private final int orderId;
        private final String status;
        public Payment(int orderId, String status) { this.orderId = orderId; this.status = status; }
        public int getOrderId() { return orderId; }
        public String getStatus() { return status; }
        @Override public String toString() { return "Payment{" + orderId + "," + status + '}'; }
    }

    static class OrderDTO {
        private final int orderId;
        private final String productName;
        private final double amount;
        public OrderDTO(int orderId, String productName, double amount) { this.orderId = orderId; this.productName = productName; this.amount = amount; }
        @Override public String toString() { return "OrderDTO{" + orderId + "," + productName + "," + amount + '}'; }
    }

    static class OrderFullDTO {
        private final int orderId;
        private final String productName;
        private final double amount;
        private final String paymentStatus;
        public OrderFullDTO(int orderId, String productName, double amount, String paymentStatus) { this.orderId = orderId; this.productName = productName; this.amount = amount; this.paymentStatus = paymentStatus; }
        @Override public String toString() { return "OrderFullDTO{" + orderId + "," + productName + "," + amount + "," + paymentStatus + '}'; }
    }
}

