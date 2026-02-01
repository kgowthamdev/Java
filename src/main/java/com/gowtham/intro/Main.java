package com.gowtham.intro;

public class Main {
    public static void main(String[] args) {

        // Student gowtham; // declaring the refernce to the object ( here not creationg
        // the object)
        // gowtham = new Student(); // creating the object and assigning the reference
        // to the object

        Student gowtham = new Student(); // declaring and creating the object in a single line
        Student kuro = new Student("Kuro", 18); // parameterized constructor
        gowtham.name = "Gowtham"; // assigning the value to the object
        gowtham.age = 21;

        System.out.println("name " + kuro.age);

        Student ram = new Student();
        System.out.println("Name: " + ram.name); // default value null
        // here Student() is the constructor of the class Student
        // Student is type and gowtham is the reference variable
        // new is a keyword to create the object

        // System.out.println("Name: " + kuro.name);
        // System.out.println("Age: " + kuro.age);

    }

}

class Student {
    String name;
    int age;

    Student() {
        this("ramMurthy", 55); // constructor chaining( calling one constructor from another constructor)
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
        // this keyword refers to the current object here it referes to kuro object "
        // this is like replacable varialble it will replace thsi with current varialbel
        // here in this progaram this will be kuro or gowtham based on the object
        // created"
    }
}
