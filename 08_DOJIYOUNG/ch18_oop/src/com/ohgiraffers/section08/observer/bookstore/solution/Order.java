package com.ohgiraffers.section08.observer.bookstore.solution;

public class Order {

    private Customer customer;
    private String orderNumber;
    private int price;

    public Order(Customer customer, String orderNumber, int price) {
        this.customer = customer;
        this.orderNumber = orderNumber;
        this.price = price;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public int getPrice() {
        return price;
    }
}