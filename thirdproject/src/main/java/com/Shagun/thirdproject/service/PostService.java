package com.Shagun.thirdproject.service;
import com.Shagun.thirdproject.model.Post;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class PostService {
//    public Post getPost(){
//
//        return new Post(1, "sample post", "This is a test post", 10);
//    }
//    Hardcoded List of posts
    private final List<Post> posts=new ArrayList<>();
//    Constructor to initialize sample data
    public PostService(){
        posts.add(new Post(1, "first post", "this is my first post", 1));
        posts.add(new Post(2, "second post", "this is my second post", 2));
        posts.add(new Post(3, "third post", "this is my third post", 3));
    }
//    Get all Posts
    public List <Post>getAllPost(){
        return posts;
    }
//    get single post by ID using traditional for loop
    public Post getPostById(long id){
        for(int i=0; i<posts.size(); i++){
            Post p=posts.get(i);  //get post at index i
            if(p.getId() == id){  //check if ID matches
                return p;  //return the post if found
            }
        }
        return null;  //return null if not found
    }

//    LAB 7 START HERE
    public Post addPost(Post post){
        posts.add(post);
        return post;
    }

    public boolean deletePost(long id){
        for(int i=0 ; i< posts.size() ; i++){
            if(posts.get(i).getId() == id){
                posts.remove(i);
                return true;
            }
        }
        return false;
    }

    public Post updatePost(long id, Post updatedPost){
        for(int i=0 ; i< posts.size() ; i++){
            Post p = posts.get(i);
            if(p.getId() == id){
                p.setTitle(updatedPost.getTitle());
                p.setContent(updatedPost.getContent());
                p.setUserId(updatedPost.getUserId());
                return p;
            }
        }
        return null;
    }
}
