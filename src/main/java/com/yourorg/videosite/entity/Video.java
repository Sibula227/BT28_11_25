package com.yourorg.videosite.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "video")
public class Video {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long videoId;
    private String title;
    private String poster;
    private Long views = 0L;
    @Column(columnDefinition = "TEXT")
    private String description;
    private Boolean active = true;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;

    // getters / setters
    public Long getVideoId(){return videoId;}
    public void setVideoId(Long id){this.videoId=id;}
    public String getTitle(){return title;}
    public void setTitle(String t){this.title=t;}
    public String getPoster(){return poster;}
    public void setPoster(String p){this.poster=p;}
    public Long getViews(){return views;}
    public void setViews(Long v){this.views=v;}
    public String getDescription(){return description;}
    public void setDescription(String d){this.description=d;}
    public Boolean getActive(){return active;}
    public void setActive(Boolean a){this.active=a;}
    public Category getCategory(){return category;}
    public void setCategory(Category c){this.category=c;}
    public User getCreatedBy(){return createdBy;}
    public void setCreatedBy(User u){this.createdBy=u;}
}
