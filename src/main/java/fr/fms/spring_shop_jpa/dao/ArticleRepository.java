package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    Article findById(long id);

    @Query("SELECT A FROM Article A WHERE A.id=:x")
    public Article getAnArticle(@Param("x") long key);

    List<Article> findAll();

    @Query("SELECT A FROM Article A")
    public List<Article> getAllArticle();

    List<Article> findByBrand(String brand);

    List<Article> findByBrandContains(String brand);

    List<Article> findByBrandContainsAndDescriptionContains(String brand, String description);

    List<Article> findByBrandAndPrice(String brand, double price);

    List<Article> findByCategory_name(String name);

    void deleteById(long id);
}
