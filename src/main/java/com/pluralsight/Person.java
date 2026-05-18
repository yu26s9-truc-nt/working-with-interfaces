package com.pluralsight;

public class Person implements Comparable<Person> {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    @Override
    public int compareTo(Person anotherPerson) {
        int compareLastName = lastName.compareTo(anotherPerson.lastName);
        if (compareLastName != 0) return compareLastName;

        int compareFirstName = firstName.compareTo(anotherPerson.firstName);
        if (compareFirstName != 0) return compareFirstName;

        return Integer.compare(age, anotherPerson.age);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " " + age;
    }
}
