package com.sms.model;

/** Abstract base class: holds what every person has (Abstraction). */
public abstract class Person {
    private String name;
    private int age;
    private String email;

    protected Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getName()  { return name; }
    public int getAge()      { return age; }
    public String getEmail() { return email; }

    public void setName(String name)   { this.name = name; }
    public void setAge(int age)        { this.age = age; }
    public void setEmail(String email) { this.email = email; }

    public abstract String getRole();
}
