package com.example.Spring_Core;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private final Employee employee1;
    private final Employee employee2;

    public EmployeeController(
            @Qualifier("humanResources") Employee employee1,Employee employee2) {
        this.employee1 = employee1;
        this.employee2=employee2;
    }

    @GetMapping("/work")
    public String getEmployeeWork() {

        return employee.getWork();
    }
}