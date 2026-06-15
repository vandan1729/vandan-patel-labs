package com.vandan.lab9.ex4;

public class Exercise4 {
    public static void main(String[] args) {
        java.util.function.BiFunction<String, Integer, Person> creator = Person::new;
        Person p1 = creator.apply("Alice", 30);
        Person p2 = creator.apply("Bob", 25);

        System.out.println(p1);
        System.out.println(p2);
    }
}
