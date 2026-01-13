package com.example.App.controller;

import com.example.App.model.User;
import com.example.App.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

private final UserRepository userRepository;

public AuthController(UserRepository userRepository) {
this.userRepository = userRepository;
}

@GetMapping("/login")
public String login() {
return "login";
}

@PostMapping("/login")
public String loginSubmit(@RequestParam String username,
@RequestParam String password,
RedirectAttributes redirectAttributes) {

return userRepository.findByUsername(username)
.filter(u -> u.getPassword().equals(password))
.map(u -> {
redirectAttributes.addFlashAttribute("message", u.getUsername());
return "redirect:/sucess";
})
.orElseGet(() -> {
redirectAttributes.addFlashAttribute("error", "Invalid credentials");
return "redirect:/login";
});
}

@GetMapping("/signup")
public String signup() {
return "signup";
}

@PostMapping("/signup")
public String signupSubmit(@RequestParam String username,
@RequestParam String password,
RedirectAttributes redirectAttributes) {

if (userRepository.findByUsername(username).isPresent()) {
redirectAttributes.addFlashAttribute("error", "Username exists");
return "redirect:/signup";
}

userRepository.save(new User(username, password));
redirectAttributes.addFlashAttribute("message", "Account created");
return "redirect:/login";
}

@GetMapping("/sucess")
public String success() {
return "sucess";
}
}