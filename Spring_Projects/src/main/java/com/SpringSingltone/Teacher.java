package com.SpringSingltone;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("teacher")
@Scope("prototype")
public class Teacher {

    private String name;

    public Teacher() {
        this.name = "Default Teacher";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Teacher [name=" + name + "]";
    }
}