package com.example.SpringAOP2.dto;

import java.time.LocalDateTime;

public class UpdateRequestDTO {
     private String name;
    private  int age;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
