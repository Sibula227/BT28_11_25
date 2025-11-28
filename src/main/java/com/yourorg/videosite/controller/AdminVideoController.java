package com.yourorg.videosite.controller;

import com.yourorg.videosite.dto.*;
import com.yourorg.videosite.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/video")
@PreAuthorize("hasRole('ADMIN')")
public class AdminVideoController {
    @Autowired private VideoService videoService;
    @Autowired private CategoryService categoryService;

    @GetMapping
    public String list(Model m){
        m.addAttribute("videos", videoService.search(null, org.springframework.data.domain.PageRequest.of(0, 100)).getContent());
        return "admin/video/list";
    }

    @GetMapping("/form")
    public String form(Model m){
        m.addAttribute("video", new VideoDTO());
        m.addAttribute("categories", categoryService.findAll());
        return "admin/video/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute VideoDTO dto, java.security.Principal principal){
        videoService.createVideo(dto, principal==null?null:principal.getName());
        return "redirect:/admin/video";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        videoService.delete(id);
        return "redirect:/admin/video";
    }
}
