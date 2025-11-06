package org.motionmakers.demo.repository;

import org.motionmakers.demo.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductsRepository extends JpaRepository<Products,Long> {
}
