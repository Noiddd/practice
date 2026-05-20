package com.practice;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PersonService {
    public String buildMessage(int age) {
        if (age < 13) return "You are a child";
        if (age < 18) return "You are a teenager";
        return "You are an adult";
    }
}
