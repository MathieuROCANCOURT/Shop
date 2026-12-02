package fr.fms.spring_shop_jpa.entities;

import jakarta.persistence.*;

import java.util.List;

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
        this.setPrice(price);
        this.category = category;
    }

    public static void displayList(List<Article> listArticle) {
        System.out.format("%-11.11s|%-20.20s|%-15.15s|%-30.30s|%-11.11s|%-16.16s%n", "IDENTIFIANT", "NOM", "MARQUE", "DESCRIPTION", "PRIX", "CATÉGORIE");
        for (Article article : listArticle) {
            System.out.format("%-11d|%-20.20s|%-15.15s|%-30.30s|%-10.02f€|%-16.16s%n",
                    article.getId(),
                    article.getName(),
                    article.getBrand(),
                    article.getDescription(),
                    article.getPrice(),
                    article.getCategory().getName());
        }
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = Double.parseDouble(String.format("%.02f", price));
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Article n°" + id + ", " + name + ", marque:" + brand + ", Description: " + description + ", prix:"
                + price + "€, catégorie: " + category.getName();
    }
}
