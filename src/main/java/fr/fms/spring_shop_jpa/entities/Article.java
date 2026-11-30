package fr.fms.spring_shop_jpa.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String brand;
    private double price;

    public Article() {
    }

    public Article(String name, String brand, double price) {
        this.name = name;
        this.brand = brand;
        this.price = price;
    }

    public long id() {
        return id;
    }

    public String name() {
        return name;
    }

    public String brand() {
        return brand;
    }

    public double price() {
        return price;
    }

    public Article setName(String name) {
        this.name = name;
        return this;
    }

    public Article setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public Article setPrice(double price) {
        this.price = price;
        return this;
    }

    @Override
    public String toString() {
        return "Article " + "n°" + id + ", name='" + name + '\'' + ", brand='" + brand + '\'' + ", price=" + price + '}';
    }
}
