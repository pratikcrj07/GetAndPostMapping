package com.pratik.learning.Ms;

//import org.apache.logging.log4j.message.Message;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloWorld {
    @GetMapping("/hello")
    public String hello(){
    //    return "hello";
        return "Pratik";
}
@GetMapping("/greet")
    public  String greetGet(){
        return"use POST method";
    }
    @PostMapping("/greet")
    @RequestMapping(value = "/greet", method = {RequestMethod.POST, RequestMethod.GET})

    public Responsec greet(@RequestBody Requestc request) {
    String name = request.getName();
    String reply = "Hello" + name + "!";
    return new Responsec(reply);
    }
}
