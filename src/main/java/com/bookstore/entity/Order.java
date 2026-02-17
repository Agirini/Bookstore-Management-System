package com.bookstore.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "orders")   // ✅ FIXED (order is reserved keyword)
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status;

    private Double totalAmount;

    // Many orders can belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // One order can have many books
    @ManyToMany
    @JoinTable(
            name = "order_books",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "books_id")
    )
    private List<Book> books;

    // ========================
    // Constructors
    // ========================

    public Order() {
    }

    public Order(String status, Double totalAmount, User user, List<Book> books) {
        this.status = status;
        this.totalAmount = totalAmount;
        this.user = user;
        this.books = books;
    }

    // ========================
    // Getters and Setters
    // ========================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }
}
