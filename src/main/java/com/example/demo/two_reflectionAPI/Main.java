package com.example.demo.two_reflectionAPI;

public class Main {
    public static void main(String[] args) {
        // Student s1 = new Student();
        Class <Student> c1 = Student.class; // -> This is a type of Reflection API : Contains Meta Data(every data of student)
        System.out.println(c1);
    }
}
