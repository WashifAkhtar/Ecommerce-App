package com.wakhtar.ecommerce.project.controller;

import com.wakhtar.ecommerce.project.config.AppConstants;
import com.wakhtar.ecommerce.project.model.Category;
import com.wakhtar.ecommerce.project.payload.CategoryDTO;
import com.wakhtar.ecommerce.project.payload.CategoryResponse;
import com.wakhtar.ecommerce.project.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;

  @GetMapping("/public/categories")
  public ResponseEntity<CategoryResponse> getAllCategories(
      @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
      @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
      @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_CATEGORIES_BY, required = false) String sortBy,
      @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_DIR, required = false) String sortOrder) {
    CategoryResponse categoryResponse = categoryService.getAllCategories(pageNumber,pageSize,sortBy,sortOrder);
    return new ResponseEntity<>(categoryResponse, HttpStatus.OK);
  }

  @PostMapping("/public/categories")
  public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
    CategoryDTO newCategoryDTO = categoryService.addCategory(categoryDTO);
    return new ResponseEntity<>(newCategoryDTO, HttpStatus.CREATED);
  }

  @DeleteMapping("/admin/categories/{category_id}")
  public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long category_id) {
    CategoryDTO deletedCategoryDTO = categoryService.deleteCategory(category_id);
    return new ResponseEntity<>(deletedCategoryDTO, HttpStatus.OK);
  }

  @PutMapping("/admin/categories/{category_id}")
  public ResponseEntity<CategoryDTO> updateCategory(@Valid @RequestBody CategoryDTO categoryDTO, @PathVariable Long category_id) {
    CategoryDTO updatedCategoryDTO  = categoryService.updateCategory(categoryDTO, category_id);
    return new ResponseEntity<>(updatedCategoryDTO, HttpStatus.OK);
  }
}

