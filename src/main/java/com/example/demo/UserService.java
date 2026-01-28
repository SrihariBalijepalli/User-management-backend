package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

   
    public User saveNewUser(User user) {
        return repo.save(user);
    }

   
    public User authUserEmailAndPassword(User user) {
        User user2 = repo.findByEmailAndPassword(
                user.getEmail(),
                user.getPassword()
        );

        if (user2 == null) {
            throw new RuntimeException("Invalid Details");
        }
        return user2;
    }
    
    public List<User> getAllTheUsers() {
		return repo.findAll();
    	
    }
    public void deleteUserById(Long id) {
    	 repo.deleteById(id);
    }
    
    public User updateUser(Long id,User updateUser) {
    	User existingUser=repo.findById(id)
    			.orElseThrow(()->new RuntimeException("User Not Found "));
    	
    	
    	existingUser.setEmail(updateUser.getEmail());
		return repo.save(existingUser);
    	
    }
    
    public User searchByEmail(String email) {
    	return repo.findByEmail(email);
    }
    
    
    
}
