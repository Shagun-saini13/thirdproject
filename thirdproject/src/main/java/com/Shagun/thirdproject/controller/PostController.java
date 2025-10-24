package com.Shagun.thirdproject.controller;
import com.Shagun.thirdproject.model.Post;
import com.Shagun.thirdproject.service.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {
    private final PostService hhh;
    public PostController(PostService ppp){
        this.hhh = ppp;
    }
//    Get all posts
    @GetMapping
//    public Post getPost(){
//        return hhh.getPost();
//    }
    public List<Post> getAllPosts(){
        return hhh.getAllPost();
    }

//    Get single post by ID
    @GetMapping("/{id}")
    public Post getPostById(@PathVariable long id){
        return hhh.getPostById(id);
    }
//LAB 7 START HERE
    @PostMapping
    public Post addPost(@RequestBody Post post){
        return hhh.addPost(post);
    }

    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable long id){
        return hhh.deletePost(id) ? "Post deleted successfully" : "Post not found";
    }

    @PutMapping("/{id}")
    public Post updatePost(@PathVariable long id, @RequestBody Post updatedPost){
        return hhh.updatePost(id, updatedPost);
    }
}
