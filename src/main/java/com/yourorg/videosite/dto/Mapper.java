package com.yourorg.videosite.dto;

import com.yourorg.videosite.entity.*;

public class Mapper {
    public static UserDTO toUserDTO(User u){
        if(u==null) return null;
        UserDTO d = new UserDTO();
        d.setUsername(u.getUsername());
        d.setFullname(u.getFullname());
        d.setEmail(u.getEmail());
        d.setPhone(u.getPhone());
        d.setAdmin(u.getAdmin());
        d.setActive(u.getActive());
        d.setImages(u.getImages());
        return d;
    }

    public static CategoryDTO toCategoryDTO(Category c){
        if(c==null) return null;
        CategoryDTO d = new CategoryDTO();
        d.setCategoryId(c.getCategoryId());
        d.setCategoryName(c.getCategoryName());
        d.setCategoryCode(c.getCategoryCode());
        d.setImages(c.getImages());
        d.setStatus(c.getStatus());
        if(c.getOwner()!=null) d.setOwnerUsername(c.getOwner().getUsername());
        return d;
    }

    public static VideoDTO toVideoDTO(Video v){
        if(v==null) return null;
        VideoDTO d = new VideoDTO();
        d.setVideoId(v.getVideoId());
        d.setTitle(v.getTitle());
        d.setPoster(v.getPoster());
        d.setViews(v.getViews());
        d.setDescription(v.getDescription());
        d.setActive(v.getActive());
        if(v.getCategory()!=null){
            d.setCategoryId(v.getCategory().getCategoryId());
            d.setCategoryName(v.getCategory().getCategoryName());
        }
        if(v.getCreatedBy()!=null) d.setCreatedBy(v.getCreatedBy().getUsername());
        return d;
    }
}
