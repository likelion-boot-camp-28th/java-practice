package com.ohgiraffers.section08.observer.bookstore.solution;

public class Book {

    private String title;
    private int price;
    private int stock;

    public Book(String title, int price, int stock) {
        this.title = title;
        this.price = price;
        this.stock = stock;
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
}