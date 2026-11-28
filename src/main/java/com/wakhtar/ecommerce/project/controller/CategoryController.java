package com.wakhtar.ecommerce.project.controller;

import com.wakhtar.ecommerce.project.model.Category;
import com.wakhtar.ecommerce.project.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;

  @GetMapping("/public/categories")
  public ResponseEntity<List<Category>> getAllCategories() {
    List<Category> categories = categoryService.getAllCategories();
    return new ResponseEntity<>(categories, HttpStatus.OK);
  }

  @PostMapping("/public/categories")
  public ResponseEntity<Category> createCategory(@RequestBody Category category) {
    categoryService.addCategory(category);
    return new ResponseEntity<>(category, HttpStatus.CREATED);
  }

  @DeleteMapping("/admin/categories/{category_id}")
  public ResponseEntity<String> deleteCategory(@PathVariable Long category_id) {
    try {
      return new ResponseEntity<>(categoryService.deleteCategory(category_id), HttpStatus.OK);
    }catch (ResponseStatusException e){
      return new ResponseEntity<>(e.getReason(), e.getStatusCode());
    }
  }

  @PutMapping("/admin/categories/{category_id}")
  public ResponseEntity<String> updateCategory(@RequestBody Category category, @PathVariable Long category_id) {
    try {
      Category savedCategory = categoryService.updateCategory(category, category_id);
      return new ResponseEntity<>("Saved Category: "+ savedCategory, HttpStatus.OK);
    }catch (ResponseStatusException e){
      return new ResponseEntity<>(e.getReason(), e.getStatusCode());
    }
  }
}

