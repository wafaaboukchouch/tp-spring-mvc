# TP Spring MVC Thymeleaf Spring Security

## Description
Application Web JEE basée sur Spring Boot permettant de gérer des produits
avec une interface web Thymeleaf et une sécurité Spring Security.

## Technologies utilisées
- Java 17
- Spring Boot 4.1.0
- Spring MVC
- Spring Data JPA
- Hibernate
- Thymeleaf
- Spring Security
- H2 Database (en mémoire)
- Bootstrap 5
- Lombok
- Maven

## Structure du projet
src/main/java/ma/projet/tp_spring_mvc/

├── entities/

│   └── Product.java

├── repositories/

│   └── ProductRepository.java

├── web/

│   └── ProductController.java

├── security/

│   └── SecurityConfig.java

└── TpSpringMvcApplication.java
src/main/resources/

├── templates/

│   ├── products.html

│   ├── formProduct.html

│   ├── login.html

│   └── notAuthorized.html

└── application.properties

## Fonctionnalités
- ✅ Afficher la liste des produits
- ✅ Ajouter un produit avec validation
- ✅ Modifier un produit
- ✅ Supprimer un produit
- ✅ Recherche des produits par nom
- ✅ Pagination
- ✅ Authentification avec Spring Security
- ✅ Gestion des rôles USER et ADMIN

## Sécurité
| Fonctionnalité | USER | ADMIN |
|----------------|------|-------|
| Voir les produits | ✅ | ✅ |
| Ajouter un produit | ❌ | ✅ |
| Modifier un produit | ❌ | ✅ |
| Supprimer un produit | ❌ | ✅ |

## Comptes utilisateurs
| Utilisateur | Mot de passe | Rôle |
|-------------|--------------|------|
| user | 1234 | USER |
| admin | 1234 | ADMIN |

## Configuration H2
```properties
spring.datasource.url=jdbc:h2:mem:productsdb
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## Accès H2 Console
- URL : http://localhost:8080/h2-console
- JDBC URL : jdbc:h2:mem:productsdb
- Username : sa
- Password : (vide)

## Lancer le projet
```bash
mvn spring-boot:run
```

## URLs de l'application
- Liste des produits : http://localhost:8080/products
- Formulaire ajout : http://localhost:8080/formProduct
- Login : http://localhost:8080/login
- H2 Console : http://localhost:8080/h2-console

## Validation du formulaire
- Nom : obligatoire, entre 3 et 50 caractères
- Prix : obligatoire, valeur positive
- Quantité : obligatoire, valeur positive

## Auteur
Wafaa Boukchouch M1 IIBDCC