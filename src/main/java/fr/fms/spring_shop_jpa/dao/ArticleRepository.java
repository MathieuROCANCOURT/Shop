package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    Article findById(long id);

    @Query("SELECT A FROM Article A WHERE A.id=:x")
    Article getAnArticle(@Param("x") long key);

    List<Article> findAll();

    Page<Article> findAll(@NonNull Pageable pageable);

    @Query("SELECT A FROM Article A")
    List<Article> getAllArticle();

    int countAllBy();

    List<Article> findByBrand(String brand);

    List<Article> findByBrandContains(String brand);

    List<Article> findByBrandContainsAndDescriptionContains(String brand, String description);

    List<Article> findByBrandAndPrice(String brand, double price);

    List<Article> findByCategory_name(String name);

    @Transactional
    @Modifying
    @Query("UPDATE Article A SET A.name=:name, A.brand=:brand, A.description=:description, A.price=:price, A.category=:category WHERE A.id=:id")
    void updateArticleById(@Param("id") long id,
                                  @Param("name") String name,
                                  @Param("brand") String brand,
                                  @Param("description") String description,
                                  @Param("price") double price,
                                  @Param("category") Category category);

    void deleteById(long id);
}
