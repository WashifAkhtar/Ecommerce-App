package com.wakhtar.ecommerce.project.service;

import com.wakhtar.ecommerce.project.exceptions.APIException;
import com.wakhtar.ecommerce.project.exceptions.ResourceNotFoundException;
import com.wakhtar.ecommerce.project.model.Category;
import com.wakhtar.ecommerce.project.payload.CategoryDTO;
import com.wakhtar.ecommerce.project.payload.CategoryResponse;
import com.wakhtar.ecommerce.project.repositories.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

  @Autowired
  private CategoryRepository categoryRepository;

  @Autowired
  private ModelMapper modelMapper;

  @Override
  public CategoryResponse getAllCategories() {
    List<Category> savedCategories= categoryRepository.findAll();
    if (savedCategories.isEmpty()){
      throw new ResourceNotFoundException("No categories present");
    }
    List<CategoryDTO> categoryDTOS = savedCategories.stream()
        .map(category -> modelMapper.map(category,CategoryDTO.class))
        .toList();
    CategoryResponse categoryResponse = new CategoryResponse();
    categoryResponse.setContent(categoryDTOS);
    return categoryResponse;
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
