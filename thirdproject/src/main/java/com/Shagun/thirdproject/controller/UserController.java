package com.Shagun.thirdproject.controller;
import com.Shagun.thirdproject.model.User;
import com.Shagun.thirdproject.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
     private final UserService ggg;
    //  Constructor injection
    public UserController(UserService fff) {
        this.ggg = fff;
    }

//    Get all users
    @GetMapping
    public List<User> getAllUsers(){
        return ggg.getAllUsers();
    }

//    Get single user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable long id){
        return ggg.getUserById(id);
    }
//LAB 7 START HERE
    @PostMapping
    public User addUser(@RequestBody User user){
        return ggg.addUser(user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable long id){
        return ggg.deleteUser(id) ? "User deleted successfully" : "User not found";
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable long id, @RequestBody User updatedUser){
        return ggg.updateUser(id, updatedUser);
    }
}
