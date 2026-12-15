package com.example.Spring_Core;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class HumanResources implements Employee {
    @Override
    public String getWork() {
        return "Human Resource is working";
    }
}