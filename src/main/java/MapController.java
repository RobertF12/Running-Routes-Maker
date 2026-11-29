package com.RRM;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//Basic main class, creates the GUI and runs all classes assosicated with SpringBootApplication
@SpringBootApplication
public class MapController {
    public static void main(String[] args) {
        SpringApplication.run(MapController.class, args);
    }
}