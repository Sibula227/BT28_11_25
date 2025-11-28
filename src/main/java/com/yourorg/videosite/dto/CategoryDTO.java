package com.yourorg.videosite.dto;
public class CategoryDTO {
    private Long categoryId;
    private String categoryName;
    private String categoryCode;
    private String images;
    private Boolean status;
    private String ownerUsername;
    // getters/setters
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
    public String getOwnerUsername(){return ownerUsername;}
    public void setOwnerUsername(String o){this.ownerUsername=o;}
}
