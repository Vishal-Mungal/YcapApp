package com.example.App;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class testController {

@GetMapping("/run")
public String run() {
return "NewFile";
}

@PostMapping("/submit")
public String submit(@RequestParam("name") String name,
RedirectAttributes redirectAttributes) {

redirectAttributes.addFlashAttribute("message", name);
return "redirect:/sucess";
}
}