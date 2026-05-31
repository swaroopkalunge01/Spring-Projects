package com.spring.model;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class LoginController {
@RequestMapping("validate")
public ModelAndView Validate(HttpServletRequest req,HttpServletResponse res){
	String u=req.getParameter("username");
	String p=req.getParameter("password");
	if(u.equals("WELCOME")&& p.equals("WELCOME@123"))
		return new ModelAndView("hello","msg","welcome"+u);
	else
		return new ModelAndView("errorpage","msg","InvalidCredentilas");
}
}