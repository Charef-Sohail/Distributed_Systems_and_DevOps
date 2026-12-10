package net.bouderhem.anass.orderservice.repositories;

import net.bouderhem.anass.orderservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
