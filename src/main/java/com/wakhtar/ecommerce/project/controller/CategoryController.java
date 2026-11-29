package com.wakhtar.ecommerce.project.controller;

import com.wakhtar.ecommerce.project.model.Category;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;

  @GetMapping("/public/categories")
  public ResponseEntity<CategoryResponse> getAllCategories() {
    CategoryResponse categoryResponse = categoryService.getAllCategories();
    return new ResponseEntity<>(categoryResponse, HttpStatus.OK);
  }

  @PostMapping("/public/categories")
  public ResponseEntity<Category> createCategory(@Valid @RequestBody Category category) {
    categoryService.addCategory(category);
    return new ResponseEntity<>(category, HttpStatus.CREATED);
  }

  @DeleteMapping("/admin/categories/{category_id}")
  public ResponseEntity<String> deleteCategory(@PathVariable Long category_id) {
    String status = categoryService.deleteCategory(category_id);
    return new ResponseEntity<>(status, HttpStatus.OK);
  }

  @PutMapping("/admin/categories/{category_id}")
  public ResponseEntity<String> updateCategory(@Valid @RequestBody Category category, @PathVariable Long category_id) {
    Category savedCategory = categoryService.updateCategory(category, category_id);
    return new ResponseEntity<>("Saved Category: "+ savedCategory, HttpStatus.OK);
  }
}

