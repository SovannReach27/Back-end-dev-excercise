package kh.edu.restfulapi.service;

import kh.edu.restfulapi.dto.CategoryCreateRequest;
import kh.edu.restfulapi.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {
    CategoryResponse create (CategoryCreateRequest categoryCreateRequest);
    List<CategoryResponse> getAll();
    void deleteById(Integer id);
    CategoryResponse getById(Integer id);
}
