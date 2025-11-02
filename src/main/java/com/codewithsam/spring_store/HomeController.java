package com.codewithsam.spring_store;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String index(){
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println(sum);
        return "index.html";
    }
}
