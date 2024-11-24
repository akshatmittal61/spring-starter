package com.akshatmittal61.spring_starter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    @GetMapping("/hello")
    public String helloworld() {
        return "Hello Hunter";
    }
}
