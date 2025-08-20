package com.victor.library.library2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index"; // vai procurar o arquivo index.html na pasta src/main/resources/templates
    }

}
