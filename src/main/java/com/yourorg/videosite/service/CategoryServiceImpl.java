package com.yourorg.videosite.service;

import com.yourorg.videosite.dto.*;
import com.yourorg.videosite.entity.*;
import com.yourorg.videosite.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired private CategoryRepository categoryRepo;
    @Autowired private UserRepository userRepo;

    @Override
    public List<CategoryDTO> findAll(){
        return categoryRepo.findAll().stream().map(Mapper::toCategoryDTO).collect(Collectors.toList());
    }
    @Override
    public CategoryDTO findById(Long id){
        return categoryRepo.findById(id).map(Mapper::toCategoryDTO).orElse(null);
    }
    @Override
    public CategoryDTO save(CategoryDTO dto, String ownerUsername){
        Category c = new Category();
        if(dto.getCategoryId()!=null) c = categoryRepo.findById(dto.getCategoryId()).orElse(new Category());
        c.setCategoryName(dto.getCategoryName());
        c.setCategoryCode(dto.getCategoryCode());
        c.setImages(dto.getImages());
        c.setStatus(dto.getStatus()==null?true:dto.getStatus());
        if(ownerUsername!=null){
            userRepo.findById(ownerUsername).ifPresent(c::setOwner);
        }
        Category saved = categoryRepo.save(c);
        return Mapper.toCategoryDTO(saved);
    }
    @Override
    public void delete(Long id){ categoryRepo.deleteById(id); }
}
