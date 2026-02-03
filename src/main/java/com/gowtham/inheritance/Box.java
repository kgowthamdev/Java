package com.gowtham.inheritance;

public class Box {

    double l;
    double h;
    double w;

    public Box() {
        this.l = -1;
        this.w = -1;
        this.h = -1;
    }

    public Box(int side) {
        this.l = side;
        this.w = side;
        this.h = side;
    }

    public Box(int l, int w, int h) {
        this.l = l;
        this.w = w;
        this.h = h;
    }

    public Box(Box oldBox) { // copy constructor
        this.l = oldBox.l;
        this.w = oldBox.w;
        this.h = oldBox.h;
    }
}
