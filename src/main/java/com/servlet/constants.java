package com.servlet;

public class constants {

    public static final String URL =
            "jdbc:mysql://localhost:3306/webprojects";

    public static final String USERNAME = "root";

    public static final String PASSWORD = "Ramya@123";

    public static final String InsertUser =
            "insert into users(username,password) values(?,?)";

    public static final String GET_USER =
            "select * from users where username=?";

    public static final String GET_ALL_EMPLOYEES =
            "select * from employee";
    public static final String GET_EMPLOYEES =
            "select * from employee where empid=?";
    public static final String UPDATE_EMPLOYEES =
            "update  employee set name=?,age=?,email=?,salary=? where empid=?";
    public static final String SAVE_EMPLOYEE =
            "insert into employee(name,age,email,salary) values(?,?,?,?)";
    public static final String DELETE_EMPLOYEE="Delete from employee where empid=?";
}