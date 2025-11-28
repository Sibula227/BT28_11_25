package com.yourorg.videosite.dto;
public class UserDTO {
    private String username;
    private String fullname;
    private String email;
    private String phone;
    private Boolean admin;
    private Boolean active;
    private String images;
    // getters & setters
    public String getUsername(){return username;}
    public void setUsername(String u){this.username=u;}
    public String getFullname(){return fullname;}
    public void setFullname(String f){this.fullname=f;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public String getPhone(){return phone;}
    public void setPhone(String p){this.phone=p;}
    public Boolean getAdmin(){return admin;}
    public void setAdmin(Boolean a){this.admin=a;}
    public Boolean getActive(){return active;}
    public void setActive(Boolean a){this.active=a;}
    public String getImages(){return images;}
    public void setImages(String i){this.images=i;}
}
