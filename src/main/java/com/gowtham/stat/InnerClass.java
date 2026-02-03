package com.gowtham.stat;

//outer class cannot be static only inner class can be static
public class InnerClass {


    class OuterClass {
       
    int a;
    String name;

    OuterClass(int a, String name) {
        this.a = a;
        this.name = name;
    }
}
    public static void main(String[] args) {

         InnerClass outerClass1 = new InnerClass();
        OuterClass outerClass = outerClass1.new OuterClass(3, "gowtham");

        System.out.println("Outer class" + outerClass.a);
        System.out.println("2nd outer class" + outerClass.name);

    }
}

