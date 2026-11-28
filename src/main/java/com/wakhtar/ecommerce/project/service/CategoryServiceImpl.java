package com.wakhtar.ecommerce.project.service;

import com.wakhtar.ecommerce.project.model.Category;
import com.wakhtar.ecommerce.project.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

  @Autowired
  private CategoryRepository categoryRepository;

  @Override
  public List<Category> getAllCategories() {
    return categoryRepository.findAll();
  }

  @Override
  public void addCategory(Category category) {
    categoryRepository.save(category);
  }

  @Override
  public Category updateCategory(Category category, Long categoryId) {
    Category savedCategory = categoryRepository.findById(categoryId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));
    category.setCategoryId(categoryId);
    return categoryRepository.save(category);
  }

  @Override
  public String deleteCategory(Long categoryId) {
    Category category = categoryRepository.findById(categoryId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));

    categoryRepository.delete(category);
    return "Category with category id " + categoryId + " deleted Successfully";
  }

}
