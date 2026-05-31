package com.mvcsearch;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller  // Add this annotation
public class FormController {
    @RequestMapping("/complexform")
    public String showForm() {
        return "complexform";
    }
    
    @RequestMapping(value="/handleform", method=RequestMethod.POST)
    public String formHandler(@ModelAttribute("student") Student student) {
        System.out.println(student);
        System.out.println(student.getAddress());
        return "success";
    }
}