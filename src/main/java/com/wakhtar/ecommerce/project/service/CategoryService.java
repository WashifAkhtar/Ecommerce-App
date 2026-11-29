package com.wakhtar.ecommerce.project.service;

import com.wakhtar.ecommerce.project.model.Category;
import com.wakhtar.ecommerce.project.payload.CategoryResponse;

import java.util.List;

public interface CategoryService {

  CategoryResponse getAllCategories();

  void addCategory(Category category);

  Category updateCategory(Category category, Long categoryId);

  String deleteCategory(Long categoryId);

}
