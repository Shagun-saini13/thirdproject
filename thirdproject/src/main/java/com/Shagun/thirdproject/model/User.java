package com.Shagun.thirdproject.model;

import lombok.Data;

@Data
public class User {
    private long id;
    private String name;
    private String email;

//    public User() {
//    }

//  Parametric Constructor
    public User(long a, String b, String c)
    {
        this.id = a;
        this.name = b;
        this.email = c;
    }

//    Getter and setter for id
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }
//    Getter and Setter for name
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
//    Getter and Setter for email
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }

}


