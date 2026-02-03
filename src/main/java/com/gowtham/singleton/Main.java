package com.gowtham.singleton;

public class Main {

    public static void main(String[] args) {

        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();

        System.out.println("Singleton Instance 1: " + singleton1);
        System.out.println("Singleton Instance 2: " + singleton2);

        System.out.println(singleton1 == singleton2); // true
    }

}
