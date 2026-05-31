package com;

public class employee {

    private int empid;
    private String name;
    private int age;
    private String email;
    private double salary;

    public employee()
    {

    }

    public employee(String name,
                    int age,
                    String email,
                    double salary) {

        this.name = name;
        this.age = age;
        this.email = email;
        this.salary = salary;
    }

    public employee(int empid,
                    String name,
                    int age,
                    String email,
                    double salary) {

        this.empid = empid;
        this.name = name;
        this.age = age;
        this.email = email;
        this.salary = salary;
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {

        return "employee [empid=" + empid
                + ", name=" + name
                + ", age=" + age
                + ", email=" + email
                + ", salary=" + salary + "]";
    }
}