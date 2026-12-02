package com.example.spring.oauth;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class Controller {

    @GetMapping("/hello")
    public String Hello(){
        System.out.println("heerrereee");
        return "hello world!";
    }

    @GetMapping("/hey")
    public String Hey(){
        return "hello world!";
    }

    @GetMapping("/userdetails")
    public Map<String,Object> getUser(@AuthenticationPrincipal OAuth2User user){
        Map<String,Object> response = new HashMap<>();
        response.put("name",user.getAttribute("name"));
        response.put("email",user.getAttribute("email"));
        response.put("picture",user.getAttribute("picture"));
        return response;
    }

}
