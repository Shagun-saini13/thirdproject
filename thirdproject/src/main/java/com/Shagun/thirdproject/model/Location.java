package com.Shagun.thirdproject.model;

import lombok.Data;

@Data
public class Location {
    private long id;
    private String name;
    private String City;

//    Default Constructor
    public Location(){
    }
//    Parametric Constructor
    public Location(long id, String name, String City){
        this.id = id;
        this.name = name;
        this.City = City;
    }

//    Getter Setter
//    Id
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }

//   Name
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

//    City
    public String getCity(){
        return City;
    }
    public void setCity(String City){
        this.City = City;
    }
}

