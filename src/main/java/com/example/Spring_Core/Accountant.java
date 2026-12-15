package com.example.Spring_Core;

import org.springframework.context.annotation.ConfigurationBeanNameGenerator;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Scope;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;

@Component
@Lazy
@Primary

@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)

public class Accountant implements Employee {

    @Override
    public String getWork() {
        return "Accountant is working on financial reports";
    }
}