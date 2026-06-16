package com.wingedtech.first_spring_app.service;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String helloworld(String name){
        return "hello world " + name;
    }
}
