package com.example.Hello.world.Sample;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class sample {

    @GetMapping
    String getTodoById(){
        return "ramana";
    }



}

