package com.cicd.PipelineLearning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class PipelineController {
    @GetMapping("/hello")
    public String getHello(){
        return "Hi! Welcome to the CI/CD Learning";
    }
}
