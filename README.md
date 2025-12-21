# Projet Spring MVC avec Thymeleaf

## Description

Ce dépôt contient une application pédagogique développée avec **Spring Boot** et **Thymeleaf**.  
L’objectif est de construire une application web simple permettant la **gestion de produits** (affichage, ajout et
suppression) avec un système **d’authentification et d’autorisation** via **Spring Security**.

L’application illustre l’intégration de plusieurs modules Spring : MVC, JPA, Validation, Security, et l’utilisation
d’une base **H2 en mémoire**.  
Le tout est présenté dans une interface web dynamique grâce à **Thymeleaf** et **Bootstrap 5**.

---

##  Structure du projet

```
tp3-spring-mvc-security/
├── src/main/java/fr/zenabkissir/tp3/spring/mvc/security/
│   ├── Tp3SpringMvcSecurityApplication.java
│   ├── entities/
│   │   └── Product.java
│   ├── repository/
│   │   └── ProductRepository.java
│   ├── security/
│   │   └── SecurityConfig.java
│   └── web/
│       └── ProductController.java
│
├── src/main/resources/
│   ├── templates/
│   │   ├── layout1.html
│   │   ├── login.html
│   │   ├── new-product.html
│   │   ├── notAuthorized.html
│   │   └── products.html
│   └── application.properties
│
└── pom.xml
```

---
## Captures d'écran

![Login](screenshots/login.png )
![ProductsAdmin](screenshots/products-admin.png)
![Add](screenshots/add.png)
![Edit](screenshots/edit.png)
![Delete](screenshots/delete.png)
![ProductsUser](screenshots/products-user.png)

---

## Technologies utilisées

| Technologie           | Version / Détail | Description courte                                             |
|-----------------------|------------------|----------------------------------------------------------------|
| **Java**              | 21               | Langage principal du projet                                    |
| **Spring Boot**       | 3.4.5            | Framework principal facilitant la configuration et le démarrage |
| **Spring Security**   | —                | Authentification et autorisation basées sur les rôles          |
| **Spring Data JPA**   | —                | Accès aux données et gestion ORM avec Hibernate                |
| **Thymeleaf** + Layout Dialect | —       | Moteur de template HTML avec système de layout                 |
| **Bootstrap**         | 5.3.5            | Framework CSS pour la mise en page responsive                  |
| **H2 Database**       | —                | Base de données en mémoire pour le développement               |
| **Lombok**            | 1.18.38          | Génération automatique de code (getters, setters, etc.)        |

---

## Conclusion

Ce projet constitue une excellente base pour comprendre :

- la structure d’un projet **Spring Boot MVC**,
- la sécurisation des routes avec **Spring Security**,
- la validation des formulaires et la persistance des données avec **JPA**,
- et la mise en page dynamique grâce à **Thymeleaf** et **Bootstrap**.

Il illustre de manière claire le fonctionnement complet d’une application web **sécurisée, modulaire et extensible**.



