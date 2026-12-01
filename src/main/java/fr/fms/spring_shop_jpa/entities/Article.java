package fr.fms.spring_shop_jpa.entities;

import jakarta.persistence.*;

@Entity
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String brand;
    private String description;
    private double price;

    @ManyToOne
    private Category category;

    public Article() {
    }

    public Article(String name, String brand, String description, double price, Category category) {
        this.name = name;
        this.brand = brand;
        this.description = description;
        this.price = price;
        this.category = category;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }

    public Article setName(String name) {
        this.name = name;
        return this;
    }

    public Article setBrand(String brand) {
        this.brand = brand;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Article setPrice(double price) {
        this.price = price;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Article " + "n°" + id + ", " + name + '\'' + ", marque:" + brand + ", Description: " + description + ", prix:" + price + '€';
    }
}
