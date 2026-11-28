package com.wakhtar.ecommerce.project.repositories;

import com.wakhtar.ecommerce.project.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
  Category findByCategoryName(@NotBlank(message = "Category Name cannot be empty") @Size(min = 5,message = "Category name must contain atleast 5 characters") String categoryName);
}
