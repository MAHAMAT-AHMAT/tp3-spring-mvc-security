package fr.zenabkissir.tp3.spring.mvc.security.repository;

import fr.zenabkissir.tp3.spring.mvc.security.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
