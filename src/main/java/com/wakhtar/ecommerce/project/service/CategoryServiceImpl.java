package com.wakhtar.ecommerce.project.service;

import com.wakhtar.ecommerce.project.exceptions.APIException;
import com.wakhtar.ecommerce.project.exceptions.ResourceNotFoundException;
import com.wakhtar.ecommerce.project.model.Category;
import com.wakhtar.ecommerce.project.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

  @Autowired
  private CategoryRepository categoryRepository;

  @Override
  public List<Category> getAllCategories() {
    List<Category> savedCategories= categoryRepository.findAll();
    if (savedCategories.isEmpty()){
      throw new ResourceNotFoundException("No categories present");
    }
    return savedCategories;
  }

  @Override
  public void addCategory(Category category) {
    Category savedCategory = categoryRepository.findByCategoryName(category.getCategoryName());
    if (savedCategory != null){
      throw new APIException("Category with the name "+ category.getCategoryName() +" already exists!");
    }
    categoryRepository.save(category);
  }

  @Override
  public Category updateCategory(Category category, Long categoryId) {
    Category savedCategory = categoryRepository.findById(categoryId)
        .orElseThrow(() -> new ResourceNotFoundException("categoryId","Category",categoryId));
    category.setCategoryId(categoryId);
    return categoryRepository.save(category);
  }

  @Override
  public String deleteCategory(Long categoryId) {
    Category category = categoryRepository.findById(categoryId)
        .orElseThrow(() -> new ResourceNotFoundException("categoryId","Category",categoryId));

    categoryRepository.delete(category);
    return "Category with category id " + categoryId + " deleted Successfully";
  }

}
