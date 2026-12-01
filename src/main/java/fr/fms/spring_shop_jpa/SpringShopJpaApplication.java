package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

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
        Map<Integer, String> menu = new HashMap<>() {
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
    public void run(String @NonNull ... args) {
        System.out.println("Bienvenue dans notre application de gestion d'articles !!!");

        int choose;
        do {
            displayMenu();
            Scanner scannerUser = new Scanner(System.in);
            System.out.print("Faites votre choix en tapant le nombre correspondant:");

            choose = scannerUser.nextInt();

            switch (choose) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 10:
                    break;
                case 11:
                    break;
                case 12:
                    System.out.println("En revoir !!! 👋");
                    break;
                default:
                    System.out.println("Votre saisie n'est pas bonne. ☹️");

            }
        } while (choose != 12);

        System.exit(0);
    }
}
