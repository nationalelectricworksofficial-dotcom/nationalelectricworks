package com.nationalelectricworks.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(path = "/")
public class PageController {


    @GetMapping(path = "/home")
    public String home(){

        return "home";


    }

    @GetMapping(path = "/repair")
    public String repair(){

        return "repair";


    }

    @GetMapping(path = "/spare")
    public String spare(){

        return "spare";


    }

    @GetMapping(path = "/about")
    public String about(){

        return "about";


    }

    @GetMapping(path = "/welding")
    public String welding(){

        return "welding";


    }




}
