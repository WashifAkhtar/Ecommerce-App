package com.wakhtar.ecommerce.project.service;

import com.wakhtar.ecommerce.project.model.Category;

import java.util.List;

public interface CategoryService {

  List<Category> getAllCategories();

  void addCategory(Category category);

  Category updateCategory(Category category, Long categoryId);

  String deleteCategory(Long categoryId);

}
