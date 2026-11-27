package com.bookadmin.entity;

public class Book {
    private Integer id;
    private String bookName;
    private String author;
    private Double price;
    private Integer stock;

    public Book(){}

    public Book(Integer id, String bookName, String author, Double price, Integer stock) {
        this.id = id;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}