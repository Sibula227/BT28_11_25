package com.yourorg.videosite.dto;
public class VideoDTO {
    private Long videoId;
    private String title;
    private String poster;
    private Long views;
    private String description;
    private Boolean active;
    private Long categoryId;
    private String categoryName;
    private String createdBy;
    // getters/setters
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
    public Long getCategoryId(){return categoryId;}
    public void setCategoryId(Long id){this.categoryId=id;}
    public String getCategoryName(){return categoryName;}
    public void setCategoryName(String n){this.categoryName=n;}
    public String getCreatedBy(){return createdBy;}
    public void setCreatedBy(String c){this.createdBy=c;}
}
