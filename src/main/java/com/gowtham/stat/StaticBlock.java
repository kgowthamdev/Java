package com.gowtham.stat;

public class StaticBlock {

    static int a = 5;
    static int b = 10;

    // this static block will be executed only once when the class is loaded into
    // the memory
    static {
        System.out.println("Static Block Executed");
        a = 15;
        b = a + 5;
    }

    public static void main(String[] args) {
        StaticBlock sb = new StaticBlock();

        System.out.println("Value of a: " + sb.a);
        System.out.println("Value of b: " + sb.b);

        sb.b += 3;
        StaticBlock sb2 = new StaticBlock();
        System.out.println("Value of a in sb2: " + sb2.a);
        System.out.println("Value of b in sb2: " + sb2.b);

    }
}