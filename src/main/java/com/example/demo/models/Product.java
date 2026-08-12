package com.example.demo.models;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true) 
    private String name;

    @Column(length = 2000) 
    private String description;
    
    private double price;
    private int volumeNumber;
    private String author;
    private String publisher;
    private String genre;
    private String image; 
    private int quantity = 1;

    public Product() {}

    public Product(String name, String description, double price, int volumeNumber, String author, String publisher, String genre, String image) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.volumeNumber = volumeNumber;
        this.author = author;
        this.publisher = publisher;
        this.genre = genre;
        this.image = image;
        this.quantity = 1; 
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getVolumeNumber() { return volumeNumber; }
    public void setVolumeNumber(int volumeNumber) { this.volumeNumber = volumeNumber; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; } 
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
