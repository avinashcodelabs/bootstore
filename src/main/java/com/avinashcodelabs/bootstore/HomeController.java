package com.avinashcodelabs.bootstore;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @Value("${app.page-size}")
    private String appName;

    @RequestMapping("/")
    public String index() {
        System.out.printf("Application Name: %s\n", appName);
        return "index.html";
    }
}
