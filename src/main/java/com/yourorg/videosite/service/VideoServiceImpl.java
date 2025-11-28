package com.yourorg.videosite.service;

import com.yourorg.videosite.dto.*;
import com.yourorg.videosite.entity.*;
import com.yourorg.videosite.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class VideoServiceImpl implements VideoService {
    @Autowired private VideoRepository videoRepo;
    @Autowired private CategoryRepository categoryRepo;
    @Autowired private UserRepository userRepo;

    @Override
    public Page<VideoDTO> search(String q, Pageable pageable){
        Page<Video> p = (q==null || q.isBlank()) ? videoRepo.findAll(pageable) : videoRepo.findByTitleContainingIgnoreCase(q, pageable);
        return p.map(Mapper::toVideoDTO);
    }

    @Override
    public VideoDTO findById(Long id){
        Optional<Video> o = videoRepo.findById(id);
        return o.map(Mapper::toVideoDTO).orElse(null);
    }

    @Override
    public VideoDTO createVideo(VideoDTO dto, String username){
        Video v = new Video();
        v.setTitle(dto.getTitle());
        v.setPoster(dto.getPoster());
        v.setDescription(dto.getDescription());
        v.setActive(dto.getActive()==null?true:dto.getActive());
        v.setViews(dto.getViews()==null?0L:dto.getViews());

        if(dto.getCategoryId()!=null){
            Category c = categoryRepo.findById(dto.getCategoryId()).orElse(null);
            v.setCategory(c);
        }
        User u = userRepo.findById(username).orElse(null);
        v.setCreatedBy(u);
        Video saved = videoRepo.save(v);
        return Mapper.toVideoDTO(saved);
    }

    @Override
    public void delete(Long id){
        videoRepo.deleteById(id);
    }
}
