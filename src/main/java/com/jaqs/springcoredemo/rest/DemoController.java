package com.jaqs.springcoredemo.rest;

import com.jaqs.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class DemoController {

    // define a field to hold the injected bean
    private Coach coach;

    // define a constructor to inject the bean
    // the @Autowired annotation tells Spring to inject the bean
    // this is a "constructor injection"
    @Autowired
    public DemoController(Coach coach) {
        this.coach = coach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout() {
        return coach.getDailyWorkout();
    }
}
