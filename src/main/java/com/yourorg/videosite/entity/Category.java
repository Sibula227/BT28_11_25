package com.yourorg.videosite.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "category")
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;
    private String categoryName;
    private String categoryCode;
    private String images;
    private Boolean status = true;

    @ManyToOne
    @JoinColumn(name = "owner_username")
    private User owner;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private Set<Video> videos;

    // getters / setters
    public Long getCategoryId(){return categoryId;}
    public void setCategoryId(Long id){this.categoryId=id;}
    public String getCategoryName(){return categoryName;}
    public void setCategoryName(String n){this.categoryName=n;}
    public String getCategoryCode(){return categoryCode;}
    public void setCategoryCode(String c){this.categoryCode=c;}
    public String getImages(){return images;}
    public void setImages(String i){this.images=i;}
    public Boolean getStatus(){return status;}
    public void setStatus(Boolean s){this.status=s;}
    public User getOwner(){return owner;}
    public void setOwner(User o){this.owner=o;}
    public Set<Video> getVideos(){return videos;}
    public void setVideos(Set<Video> v){this.videos=v;}
}
