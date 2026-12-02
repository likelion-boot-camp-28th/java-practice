package com.ohgiraffers.com.ohgiraffers.level03.hard.order.controller;

import com.ohgiraffers.com.ohgiraffers.level03.hard.order.model.dto.OrderDTO;
import com.ohgiraffers.com.ohgiraffers.level03.hard.order.model.dto.OrderItem;

import java.util.List;
import java.util.stream.Collectors;

public class OrderAnalyzer {
    private List<OrderDTO> orders;

    public OrderAnalyzer(List<OrderDTO> orders) {
        this.orders = orders;
    }

    public int totalQuantity(){
        return orders.stream().flatMap(o -> o.getItems().stream()).mapToInt(OrderItem::getQuantity).sum();
    }

    public int totalSales(){
        return orders.stream().mapToInt(OrderDTO::getTotal).reduce(0,(a, b) -> a + b);
    }

    public boolean hasBigOrder(int limit){
        return orders.stream().anyMatch(o -> o.getTotal() >= limit);
    }

    public boolean allHaveItems(){
        return orders.stream().allMatch(o -> !o.getItems().isEmpty());
    }

    public String topCustomers(int n){
        return orders.stream().sorted((a,b) -> b.getTotal() - a.getTotal()).limit(n).map(OrderDTO::getCustomer).collect(Collectors.joining(", "));
    }
}
