package com.ved.Ecommerce.Project.repo;

import com.ved.Ecommerce.Project.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
