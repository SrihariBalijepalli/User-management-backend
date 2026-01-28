package com.example.demo;
		

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;	
import org.springframework.web.bind.annotation.RestController;
@RestController
@CrossOrigin("http://localhost:5173/")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User saveNewUser(@RequestBody User user) {
        return service.saveNewUser(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return service.authUserEmailAndPassword(user);
    }
    @GetMapping("/users")
    public List<User> getUsers(){
		return service.getAllTheUsers();
    	
    }
    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id) {
    	service.deleteUserById(id);
    }
    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable Long id,@RequestBody User user) {
		return service.updateUser(id, user);
    	
    }
    
    @GetMapping("/search/{email}")
    public User searchByEmail(@PathVariable String email) {
    	return service.searchByEmail(email);
    	
    }

}
