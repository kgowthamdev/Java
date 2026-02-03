package com.gowtham.intro;

public class WrapperExample {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        Swap(a, b);
        System.out.println("After Swap method a: " + a + " b: " + b);// 20 10
    }

    static void Swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Inside Swap method a: " + a + " b: " + b);// 20 10

    }
}