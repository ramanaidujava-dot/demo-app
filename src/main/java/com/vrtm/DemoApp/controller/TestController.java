package com.vrtm.DemoApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

 @GetMapping("/")
    public String getDetails(){
     return "Hello, welcome to VRTM Global Technologies!";
 }

}
