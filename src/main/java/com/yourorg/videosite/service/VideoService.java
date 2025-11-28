package com.yourorg.videosite.service;

import com.yourorg.videosite.dto.VideoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VideoService {
    Page<VideoDTO> search(String q, Pageable pageable);
    VideoDTO findById(Long id);
    VideoDTO createVideo(com.yourorg.videosite.dto.VideoDTO dto, String username);
    void delete(Long id);
}
