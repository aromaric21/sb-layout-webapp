package com.ngr.webapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"", "/"})
    public String HomePage(){
        return "index";
    }

    @GetMapping("/about")
    public String AboutPage(){
        return "about";
    }

    @GetMapping("/profile")
    public String ProfilePage(){
        return "profile";
    }

    @GetMapping("/project")
    public String ProjectPage(){
        return "profile";
    }

    @GetMapping("/contact")
    public String ContactPage(){
        return "contact";
    }
}
