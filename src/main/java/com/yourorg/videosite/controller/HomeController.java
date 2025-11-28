package com.yourorg.videosite.controller;

import com.yourorg.videosite.dto.VideoDTO;
import com.yourorg.videosite.service.VideoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final VideoService videoService;

    public HomeController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping("/")
    public String index() {
        return "home";
    }

    @GetMapping("/videos")
    public String videoList(Model model,
                            @RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(required = false) String q) {

        Page<VideoDTO> videos = videoService.search(q, PageRequest.of(page, size));
        model.addAttribute("videos", videos.getContent()); // gửi danh sách video
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", videos.getTotalPages());
        model.addAttribute("q", q);
        return "videos/list";
    }
}
