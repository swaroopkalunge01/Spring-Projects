package com.springnewcontroller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Homenewcontroller {
@GetMapping("/home")
public String home(Model model) {
	System.out.println("this is home url");
	model.addAttribute("name","Swaroop");
	model.addAttribute("id", 1421);
	List<String> friends = new ArrayList<String>();
	friends.add("Saurabh");
	friends.add("Abhishek");
	friends.add("Sachin");
	model.addAttribute("f",friends);
	return "index";
}
}
