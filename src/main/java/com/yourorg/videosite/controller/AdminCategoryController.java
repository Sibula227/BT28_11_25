package com.yourorg.videosite.controller;

import com.yourorg.videosite.dto.CategoryDTO;
import com.yourorg.videosite.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/category")
@PreAuthorize("hasRole('ADMIN')")
public class AdminCategoryController {
    @Autowired private CategoryService categoryService;

    @GetMapping
    public String list(Model m){
        m.addAttribute("categories", categoryService.findAll());
        return "admin/category/list";
    }

    @GetMapping("/form")
    public String form(@RequestParam(required=false) Long id, Model m){
        if(id!=null) m.addAttribute("category", categoryService.findById(id));
        else m.addAttribute("category", new CategoryDTO());
        return "admin/category/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute CategoryDTO dto){
        // for demo we don't fetch owner, left null
        categoryService.save(dto, null);
        return "redirect:/admin/category";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        categoryService.delete(id);
        return "redirect:/admin/category";
    }
}
