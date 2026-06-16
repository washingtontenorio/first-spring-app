package com.wingedtech.first_spring_app.controller;

import com.wingedtech.first_spring_app.domain.User;
import com.wingedtech.first_spring_app.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/hello-world")
public class HelloWorldController {

    @Autowired
    private HelloWorldService helloWorldService;

    @GetMapping
    public String helloWorld() {
        return helloWorldService.helloworld("Washington Tenório");
    }

    @PostMapping("/{id}")
    public String helloWorldPost(@PathVariable("id") String id,@RequestParam(value = "filter", defaultValue = "none") String filter, @RequestBody User body) {
        return "hello world " + filter;

    }
}
