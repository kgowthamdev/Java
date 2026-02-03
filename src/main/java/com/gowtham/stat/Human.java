package com.gowtham.stat;

public class Human {

    String name;
    int age;
    static int population = 0;

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
        Human.population++;
    }

}
