package com.wakhtar.ecommerce.project.service;

import com.wakhtar.ecommerce.project.model.Category;
import com.wakhtar.ecommerce.project.payload.CategoryDTO;
import com.wakhtar.ecommerce.project.payload.CategoryResponse;

import java.util.List;

public interface CategoryService {

  CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

  CategoryDTO addCategory(CategoryDTO categoryDTO);

  CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);

  CategoryDTO deleteCategory(Long categoryId);

}
