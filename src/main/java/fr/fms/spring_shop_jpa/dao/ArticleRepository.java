package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByBrand(String brand);

    List<Article> findByBrandContains(String brand);

    List<Article> findByBrandAndPrice(String brand, double price);

    List<Article> findByCategory_name(String name);
}
