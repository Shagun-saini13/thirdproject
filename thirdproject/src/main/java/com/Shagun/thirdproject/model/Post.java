package com.Shagun.thirdproject.model;
import lombok.Data;

@Data

public class Post {
    private long id;
    private String title;
    private String content;
    private long UserId;
//    Default Constructor
    public Post() {
    }
//    Parametric Constructor
    public Post(long id, String title, String content, long UserId) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.UserId = UserId;
    }

//    Getter Setter
//    id
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }

//    title
    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }

//    content
    public String getContent(){
        return content;
    }
    public void setContent(String content){
        this.content = content;
    }

//    UserId
    public long getUserId(){
        return UserId;
    }
    public void setUserId(long UserId){
        this.UserId = UserId;
    }
};
