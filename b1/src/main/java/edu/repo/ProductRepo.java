package edu.repo;

import edu.model.entity.Category;
import edu.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    List<Product> findByProductNameContainingIgnoreCase(String keyword);

    List<Product> findByCategory(Category category);

    List<Product> findByProductNameContainingIgnoreCaseAndCategory(String keyword, Category category);
}
