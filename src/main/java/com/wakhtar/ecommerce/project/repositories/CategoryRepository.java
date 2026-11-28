package com.wakhtar.ecommerce.project.repositories;

import com.wakhtar.ecommerce.project.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.*;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
}
