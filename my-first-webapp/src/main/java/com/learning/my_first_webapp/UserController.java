package com.learning.my_first_webapp;

import com.learning.myfirstwebapp.user.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable; // Make sure to add this import


import java.util.ArrayList;
import java.util.List;


@Controller
public class UserController {
	
	private List<User> userList = new ArrayList<>();
	private static long nextId = 1;
	
	//for registration form 
	
	@GetMapping("/register")
	public String showRegistrationForm(Model model) {
		
		model.addAttribute("user", new User());
		return "registration-form";
				
	}
	
	@PostMapping("/registerAction")
	public String processRegistration(@ModelAttribute("user") User user) {

	    // ఈ లైన్ చాలా ముఖ్యం: యూజర్‌కు ఐడీని సెట్ చేసి, కౌంటర్‌ను పెంచుతున్నాం
	    user.setId(nextId++); 
		userList.add(user);
		return "redirect:/users";
	}
	
	//for listing
	@GetMapping("/users")
	
	public String showUserList(Model model) {
		 
	  
		model.addAttribute("users",userList);
		
		return "users-list";
		
	}
	
	
	// edit form showing 
	
	
	@GetMapping("/edit/{id}")
	
	public String showUpdateForm(@PathVariable("id") Long id, Model model) {
		
		//@PathVariable("id") Long id: This tells Spring to take the value from the URL's {id} part and put it into the id variable.
		
		User userToEdit = userList.stream()
	            .filter(user -> user.getId().equals(id))
	            .findFirst()
	            .orElseThrow(() -> new IllegalArgumentException("Invalid user Id:" + id));
	    
	    // Add the found user to the model to pre-populate the form
	    model.addAttribute("user", userToEdit);
	    
	    // Return the name of the edit form
	    return "update-form";
	}
	
	
	// update user action 
	
	@PostMapping("/update")
	public String updateUser(@ModelAttribute("user") User updatedUser) {
	    // Find the original user in the list and update their details
	    for (int i = 0; i < userList.size(); i++) {
	        if (userList.get(i).getId().equals(updatedUser.getId())) {
	            userList.set(i, updatedUser);
	            break;
	        }
	    }
	    return "redirect:/users";
	}
	
	
	// delete user action
	@GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        // Find the user with the given id from the list and remove them
        userList.removeIf(user -> user.getId().equals(id));
        
        // Redirect back to the user list page
        return "redirect:/users";
    }
	
	
}
