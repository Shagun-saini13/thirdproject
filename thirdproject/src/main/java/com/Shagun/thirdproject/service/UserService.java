package com.Shagun.thirdproject.service;
import com.Shagun.thirdproject.model.User;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class UserService
{
//    public User getUser(){
//
//        return new User(1, "john doe", "johndoe@gmail.com");
//    }
//    Hardcoded List of users
    private final List<User> users = new ArrayList<>();
//    Constructor to initialize sample data
    public UserService() {
        users.add(new User(1, "John Doe", "john.doe@example.com"));
        users.add(new User(2, "Alice Smith", "alice.smith@example.com"));
        users.add(new User(3, "Bob Johnson", "bob.johnson@example.com"));
    }
//    Get all users
    public List<User> getAllUsers() {
        return users;
    }

//    Get single user by ID using traditional for loop
    public User getUserById(long id) {
        for(int i=0 ; i<users.size() ; i++) {
            User u = users.get(i); //get user at index i
            if(u.getId() == id) {  //check if ID matches
                return u;  //return the user if found
            }
        }
        return null; // return null if not found
    }
//    LAB 7 START FROM HERE
//    Add new user
    public User addUser(User user){
        users.add(user);  // add user to list
        return user;
    }
//    Delete user by ID
    public boolean deleteUser(long id){
        for(int i=0 ; i< users.size() ; i++){
            if(users.get(i).getId() == id){
                users.remove(i); // remove user
                return true;     // return success
            }
        }
        return false; // return false if not found
    }
//    Update user by ID
    public User updateUser(long id, User updatedUser){
        for(int i = 0 ; i< users.size() ; i++){
            User u = users.get(i);
            if(u.getId() == id){
                u.setName(updatedUser.getName());
                u.setEmail(updatedUser.getEmail());
                return u; // return updated user
            }
        }
        return null;  //return null if not found
    }
}