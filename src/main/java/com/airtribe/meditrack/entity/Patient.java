package com.airtribe.meditrack.entity;

public class Patient extends Person {

    private int age;

    public Patient(int id, String name, String phone, int age) {
        super(id, name, phone);
        this.age = age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Patient{id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", age=" + age + '}';
    }
}