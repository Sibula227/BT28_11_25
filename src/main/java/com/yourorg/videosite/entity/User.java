package com.yourorg.videosite.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {
    @Id
    private String username;

    private String password;
    private String phone;
    private String fullname;
    private String email;
    private Boolean admin = false;
    private Boolean active = true;
    private String images;

    @OneToMany(mappedBy = "owner")
    private Set<Category> categories;

    // getters / setters
    // (use Lombok @Data if you prefer)
    public String getUsername(){return username;}
    public void setUsername(String u){this.username=u;}
    public String getPassword(){return password;}
    public void setPassword(String p){this.password=p;}
    public String getPhone(){return phone;}
    public void setPhone(String p){this.phone=p;}
    public String getFullname(){return fullname;}
    public void setFullname(String f){this.fullname=f;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public Boolean getAdmin(){return admin;}
    public void setAdmin(Boolean a){this.admin=a;}
    public Boolean getActive(){return active;}
    public void setActive(Boolean a){this.active=a;}
    public String getImages(){return images;}
    public void setImages(String i){this.images=i;}
    public Set<Category> getCategories(){return categories;}
    public void setCategories(Set<Category> c){this.categories=c;}
}
