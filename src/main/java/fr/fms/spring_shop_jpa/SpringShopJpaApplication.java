package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public SpringShopJpaApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringShopJpaApplication.class, args);
    }

    private void displayMenu() {
        Map<Integer, String> menu = new HashMap<Integer, String>() {
            {
                put(1, "Afficher tous les articles sans pagination");
                put(2, "Afficher tous les articles avec pagination");
                put(3, "Ajouter un article");
                put(4, "Afficher un article");
                put(5, "Supprimer un article");
                put(6, "Modifier un article");
                put(7, "Ajouter une catégorie");
                put(8, "Afficher une catégorie");
                put(9, "Supprimer une catégorie");
                put(10, "Mettre à jour une catégorie");
                put(11, "Afficher tous les articles d'une catégorie");
                put(12, "Sortir du programme");
            }
        };

        for (Map.Entry<Integer, String> entry : menu.entrySet()) {
            int key = entry.getKey();
            if (key == 3 || key == 7 || key == 12) {
                System.out.println(String.valueOf('*').repeat(30));
            }
            System.out.println(key + ": " + entry.getValue());
        }
    }

    @Override
    public void run(String... args) {
        Category smartphone = categoryRepository.save(new Category("Smartphone"));
        Category tablet = categoryRepository.save(new Category("Tablette"));
        Category pc = categoryRepository.save(new Category("PC"));

        articleRepository.save(new Article("Galaxy S42", "Samsung", 1000, smartphone));
        articleRepository.save(new Article("iPhone 28, 5 Perfect Pro Max Super", "Apple", 2000, smartphone));
        articleRepository.save(new Article("SpaceTab", "Samsung", 100, tablet));
        articleRepository.save(new Article("ePad", "Apple", 99.99, tablet));
        articleRepository.save(new Article("R510", "Asus", 2000, pc));
        articleRepository.save(new Article("F2200X", "MSI", 1000, pc));

        for (Article article : articleRepository.findByCategory_name(smartphone.getName())) {
            System.out.println(article);
        }
    }
}
