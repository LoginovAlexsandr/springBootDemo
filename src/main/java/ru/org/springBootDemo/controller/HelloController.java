package ru.org.springBootDemo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.org.springBootDemo.SystemProfile;

@RestController
public class HelloController {

    @Value("${hello.from:undefined}")
    private String from;

    private final SystemProfile profile;

    public HelloController(SystemProfile profile) {
        this.profile = profile;
    }

    @GetMapping("/")
    public String hello() {
        return String.format("Hello from %s, %s", from, profile.getProfile());
    }
}