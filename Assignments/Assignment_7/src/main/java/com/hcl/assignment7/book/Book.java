package com.hcl.assignment7.book;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String author;

    protected Book() {}
    public Book(String title, String author) { this.title = title; this.author = author; }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public void update(String title, String author) { this.title = title; this.author = author; }
}
