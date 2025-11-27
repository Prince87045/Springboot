package com.scm.scm20.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {

    @RequestMapping("/home")
    public String home(Model model){
        model.addAttribute("name", "prince");
        model.addAttribute("youtubechannel", "princetechnology");  
        model.addAttribute("githubrepo", "https://github.com/Prince87045/");     
        System.out.println("home page handler");
        return "home";
    }
}
