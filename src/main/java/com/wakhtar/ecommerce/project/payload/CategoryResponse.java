package com.wakhtar.ecommerce.project.payload;

import com.wakhtar.ecommerce.project.model.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
  private List<CategoryDTO> content;
  private Integer pageNumber;
  private Integer pageSize;
  private Long totalElemets;
  private Integer totalPages;
  private boolean lastPage;
}
