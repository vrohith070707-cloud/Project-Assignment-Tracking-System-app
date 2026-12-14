package com.fsd33.assignment.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.index.Indexed; import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="users")
public class AppUser {
 @Id private String id; private String fullName; @Indexed(unique=true) private String email; private String password; private Role role;
 public AppUser(){} public AppUser(String fullName,String email,String password,Role role){this.fullName=fullName;this.email=email;this.password=password;this.role=role;}
 public String getId(){return id;} public void setId(String v){id=v;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPassword(){return password;} public void setPassword(String v){password=v;} public Role getRole(){return role;} public void setRole(Role v){role=v;}
}
