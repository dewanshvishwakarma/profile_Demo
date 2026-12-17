package com.DV.profile_Demo.Controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/demo")
public class DemoController {

//    private String message="LOCAL :  hello welcome to my application";

    @Value("${app.welcome.message}")
    private String message;

    @GetMapping ("/greet")
    public ResponseEntity<String> greet(){
        return ResponseEntity.ok(message);
    }

}
