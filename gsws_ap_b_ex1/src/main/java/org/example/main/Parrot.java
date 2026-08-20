package org.example.main;

import javax.annotation.PostConstruct;

public class Parrot{
    private String name;

    @PostConstruct
    public void init(){
        this.name = "Koko";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}