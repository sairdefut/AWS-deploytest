package com.aws.deploy.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/aws/api")
@Tag(name = "aws-controller-test")
public class AwsController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World from AWS!";
    }

    @PostMapping("/hello/post")
    public String helloPost() {
        return "Hello World POST from AWS!";
    }
}
