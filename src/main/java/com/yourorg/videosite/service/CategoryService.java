package com.yourorg.videosite.service;
import com.yourorg.videosite.dto.CategoryDTO;
import java.util.List;

public interface CategoryService {
    List<CategoryDTO> findAll();
    CategoryDTO findById(Long id);
    CategoryDTO save(CategoryDTO dto, String ownerUsername);
    void delete(Long id);
}
