package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.PageRequest;

import java.util.*;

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
        };
        menu.put(1, "Afficher tous les articles sans pagination");
        menu.put(2, "Afficher tous les articles avec pagination");
        menu.put(3, "Ajouter un article");
        menu.put(4, "Afficher un article");
        menu.put(5, "Supprimer un article");
        menu.put(6, "Modifier un article");
        menu.put(7, "Ajouter une catégorie");
        menu.put(8, "Afficher une catégorie");
        menu.put(9, "Supprimer une catégorie");
        menu.put(10, "Mettre à jour une catégorie");
        menu.put(11, "Afficher tous les articles d'une catégorie");
        menu.put(12, "Sortir du programme");

        for (Map.Entry<Integer, String> entry : menu.entrySet()) {
            int key = entry.getKey();
            if (key == 3 || key == 7 || key == 12) {
                System.out.println(String.valueOf('*').repeat(30));
            }
            System.out.println(key + ": " + entry.getValue());
        }
    }

    private void paginationMenu() {
        Map<String, String> menu = new HashMap<>() {
        };
        menu.put("EXIT", "pour sortir de la pagination.");
        menu.put("PREV", "pour afficher la page précédente.");
        menu.put("NEXT", "pour afficher la page suivant.");
        menu.put("PAGE", "puis 7 pour afficher 7 articles par page (par défaut, c'est 5).");

        for (Map.Entry<String, String> entry : menu.entrySet()) {
            System.out.println(entry.getKey() + "\t" + entry.getValue());
        }
        System.out.println();
    }

    private void displayPage(int actualPage, int pageSize) {
        int totalPage = (this.articleRepository.countAllBy() - 1) / pageSize;

        System.out.print("  PREV [");
        for (int index = 0; index <= totalPage; index++) {
            if (actualPage == index) {
                System.out.print(" {" + index + "}");
            } else {
                System.out.print("  " + index);
            }
        }
        System.out.print(" ] NEXT\n");
    }

    private void paginationDisplay(Scanner scanner) {
        int nbPage = 0;
        int pageSize = 5;
        String inputUser = "";

        this.paginationMenu();

        while (!inputUser.equalsIgnoreCase("EXIT")) {
            if (inputUser.equalsIgnoreCase("MENU")) {
                this.paginationMenu();
            } else {
                Article.displayList(this.articleRepository.findAll(PageRequest.of(nbPage, pageSize)).getContent());
                this.displayPage(nbPage, pageSize);
            }

            System.out.print("Tapez MENU pour Afficher le menu de pagination.");
            inputUser = scanner.nextLine();

            int[] afterCommand = actionAfterInputUser(inputUser, nbPage, pageSize);
            nbPage = afterCommand[0];
            pageSize = afterCommand[1];
        }
    }

    private int[] actionAfterInputUser(String inputUser, int nbPage, int pageSize) {
        if (inputUser.equalsIgnoreCase("NEXT") && nbPage < (articleRepository.countAllBy() - 1) / pageSize) {
            nbPage++;
        } else if (inputUser.equalsIgnoreCase("PREV") && nbPage != 0) {
            nbPage--;
        } else if (inputUser.toUpperCase().startsWith("PAGE")) {
            if (inputUser.split(" ").length == 2) {
                int numberUser = Integer.parseInt(Arrays.stream(inputUser.split(" ")).toArray()[1].toString());
                if (numberUser > 0) {
                    pageSize = numberUser;
                    if (pageSize * nbPage >= articleRepository.countAllBy() - 1) {
                        nbPage = (articleRepository.countAllBy() - 1) / pageSize;
                    }
                }
            } else {
                System.err.println("Erreur saisie utilisateur.");
            }
        }

        return new int[]{nbPage, pageSize};
    }

    @Override
    public void run(String @NonNull ... args) {
        System.out.print("Bienvenue dans notre application de gestion d'articles !!!\n");
        Scanner scannerUser = new Scanner(System.in);

        int choose;
        do {
            displayMenu();
            System.out.print("Faites votre choix en tapant le nombre correspondant:");

            choose = scannerUser.nextInt();
            scannerUser.nextLine();

            switch (choose) {
                case 1:
                    Article.displayList(this.articleRepository.getAllArticle());
                    break;
                case 2:
                    paginationDisplay(scannerUser);
                    break;
                case 3: {
                    Article article = new Article();
                    System.out.print("Quelle est le nom de l'article ?");
                    article.setName(scannerUser.nextLine());
                    System.out.print("Quelle est la marque de l'article ?");
                    article.setBrand(scannerUser.nextLine());
                    System.out.print("Quelle est la description de l'article ?");
                    article.setDescription(scannerUser.nextLine());
                    System.out.print("Quelle est le prix de l'article ?");
                    article.setPrice(scannerUser.nextDouble());
                    scannerUser.nextLine();
                    System.out.print("Quelle est la catégorie de l'article ?");
                    String categoryName = scannerUser.nextLine();

                    if (categoryRepository.getCategoryByName(categoryName) == null) {
                        Category category = new Category(categoryName);
                        categoryRepository.save(category);
                    }
                    article.setCategory(categoryRepository.getCategoryById(article.getId()));
                    articleRepository.save(article);
                    break;
                }
                case 4:
                    System.out.print("Veuillez saisir l'id de l'article: ");
                    System.out.print(articleRepository.getAnArticle(scannerUser.nextInt()) + "\n");
                    scannerUser.nextLine();
                    break;
                case 5:
                    System.out.print("Veuillez saisir l'id de l'article que vous voulez supprimer: ");
                    articleRepository.deleteById(scannerUser.nextInt());
                    scannerUser.nextLine();
                    break;
                case 6: {
                    System.out.print("Veuillez saisir l'id de l'article que vous voulez modifier: ");

                    Article article = articleRepository.getAnArticle(scannerUser.nextInt());
                    scannerUser.nextLine();

                    if (article == null) {
                        System.err.print("L'id que vous avez saisie n'est pas présent dans la base de donnée.\n");
                        break;
                    }
                    System.out.print(article + "\n");
                    System.out.print("Quelle est le nouveau nom de l'article ?");
                    article.setName(scannerUser.nextLine());
                    System.out.print("Quelle est la nouvelle marque de l'article ?");
                    article.setBrand(scannerUser.nextLine());
                    System.out.print("Quelle est la nouvelle description de l'article ?");
                    article.setDescription(scannerUser.nextLine());
                    System.out.print("Quelle est le nouveau prix de l'article ?");
                    article.setPrice(scannerUser.nextDouble());
                    scannerUser.nextLine();
                    System.out.print("Quelle est la nouvelle catégorie de l'article ?");
                    String categoryName = scannerUser.nextLine();

                    if (categoryRepository.getCategoryByName(categoryName) == null) {
                        Category category = new Category(categoryName);
                        categoryRepository.save(category);
                    }
                    article.setCategory(categoryRepository.getCategoryByName(categoryName));
                    articleRepository.updateArticleById(
                            article.getId(),
                            article.getName(),
                            article.getBrand(),
                            article.getDescription(),
                            article.getPrice(),
                            article.getCategory());
                    break;
                }
                case 7:
                    System.out.print("Quelle est le nom du nouveau catégorie ?");
                    categoryRepository.save(new Category(scannerUser.nextLine()));
                    break;
                case 8:
                    System.out.print("Quelle est le nom du catégorie que vous cherchez ?");
                    System.out.print(categoryRepository.getCategoryByName(scannerUser.nextLine()) + "\n");
                    break;
                case 9: {
                    System.out.print("Quelle est l'id du catégorie que vous souhaitez supprimer ?");
                    long categoryId = scannerUser.nextLong();
                    categoryRepository.deleteCategoryById(categoryId);
                    categoryRepository.deleteById(categoryId);
                    scannerUser.nextLine();
                    break;
                }
                case 10: {
                    System.out.print("Quelle est l'id du catégorie que vous souhaitez changer ?");
                    long categoryId = scannerUser.nextLong();
                    System.out.print(categoryRepository.getCategoryById(categoryId) + "\n");
                    scannerUser.nextLine();
                    System.out.print("Quelle sera le nouveau nom de la catégorie ?");
                    categoryRepository.updateCategoryById(categoryId, scannerUser.nextLine());
                    break;
                }
                case 11: {
                    System.out.println("Quelle catégorie chercher-vous ?");
                    for (Article article : articleRepository.findByCategory_name(scannerUser.nextLine())) {
                        System.out.println(article);
                    }
                    break;
                }
                case 12:
                    System.out.print("En revoir !!! 👋\n");
                    break;
                default:
                    System.out.println("Votre saisie n'est pas bonne. ☹️");

            }
        } while (choose != 12);

        System.exit(0);
    }
}
