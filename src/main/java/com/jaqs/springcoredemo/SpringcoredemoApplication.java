package com.jaqs.springcoredemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Used for component scanning outside the default package
/*@SpringBootApplication(
        scanBasePackages = {"com.jaqs.springcoredemo",
                            "com.jaqs.util"})*/

@SpringBootApplication
public class SpringcoredemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringcoredemoApplication.class, args);
    }

}
