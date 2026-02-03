package com.gowtham.inheritance;

public class Boxweight extends Box {

    int weight;

    public Boxweight() {
        this.weight = -1;
    }

    public Boxweight(int l, int w, int h, int weight) {
        super(l, w, h);// this will call the parent class constructor
        // initialize the parent class variables in the constructor
        this.weight = weight;
    }

}
