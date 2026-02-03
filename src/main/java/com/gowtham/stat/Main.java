package com.gowtham.stat;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello from com.gowtham.stat.Main");
        Human gowth = new Human("Rahul", 22);
        System.out.println("Population: " + Human.population);
        Human alex = new Human("Alex", 30);
        System.out.println("Population: " + Human.population);

    }

    static class Human {

        String name;
        int age;
        static int population = 0;

        public Human(String name, int age) {
            this.name = name;
            this.age = age;
            Human.population++;
        }

    }

}
