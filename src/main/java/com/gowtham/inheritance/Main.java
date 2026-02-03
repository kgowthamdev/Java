package com.gowtham.inheritance;

public class Main {

    public static void main(String[] args) {

        Box box1 = new Box();
        Box box2 = new Box(5);
        Box box3 = new Box(2, 3, 4);
        // Box box4 = new Box(box3);
        System.out.println("Box1 dimensions: " + box1.l + " " + box1.w + " " + box1.h);
        System.out.println("Box2 dimensions: " + box2.l + " " + box2.w + " " + box2.h);

        Boxweight box4 = new Boxweight(1, 2, 3, 4);
        System.out.println("Box4 dimensions: " + box4.l + " " + box4.w + " " + box4.h + " Weight: " + box4.weight);
    }
}
