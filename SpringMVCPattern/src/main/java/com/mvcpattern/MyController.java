package com.mvcpattern;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController {

    @ResponseBody
    @GetMapping("/helloPage")
    public ModelAndView openHelloPage() {
        System.out.println("openHelloPage() method executed");
        ModelAndView mav = new ModelAndView();
        mav.setViewName("Hello");
        return mav;
    }

    @GetMapping("/aboutUs")
    public String openAboutUsPage() {
        return "about-us";
    }

    @GetMapping("/myForm")
    public String openMyFormPage() {
        return "My-Form";
    }

    /*
    // Using HttpServletRequest (older approach)
    @PostMapping("/submitForm")
    public String handleMyForm(HttpServletRequest req) {
        String myname = req.getParameter("name1");
        String myemail = req.getParameter("email1");
        String myphno = req.getParameter("phoneno1");

        System.out.println("Name: " + myname);
        System.out.println("Email Id: " + myemail);
        System.out.println("Phone: " + myphno);

        return "profile";
    }
    */

    /*
    // Using individual @RequestParam
    @PostMapping("/submitForm")
    public String handleMyForm(
        @RequestParam("name1") String myname,
        @RequestParam("email1") String myemail,
        @RequestParam("phoneno1") String myphno,
        Model model) {

        System.out.println("Name: " + myname);
        System.out.println("Email Id: " + myemail);
        System.out.println("Phone: " + myphno);

        model.addAttribute("model_name", myname);
        model.addAttribute("model_email", myemail);
        model.addAttribute("model_phno", myphno);

        return "profile";
    }
    */

    // Using User object for form binding
    @PostMapping("/submitForm")
    public String handleMyForm(
        @RequestParam("name") String myname,
        @RequestParam("email") String myemail,
        @RequestParam("phno") String myphno,
        Model model) {

        System.out.println("Name: " + myname);
        System.out.println("Email Id: " + myemail);
        System.out.println("Phone: " + myphno);

        User user = new User();
        user.setName(myname);
        user.setEmail(myemail);
        user.setPhno(myphno);

        model.addAttribute("model_name", user);

        return "profile";
    }

    /*
    // Using @ModelAttribute
    @PostMapping("/submitForm")
    public String handleMyForm(@ModelAttribute User user) {
        System.out.println("Name: " + user.getName());
        System.out.println("Email Id: " + user.getEmail());
        System.out.println("Phone: " + user.getPhno());

        return "profile";
    }
    */
}
