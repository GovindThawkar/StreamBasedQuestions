package com.src;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;
    private int age;

    public Employee(int id,String name,String department,double salary,int age){
        this.id=id;
        this.name=name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }
    public int getId(){
        return id;
    }
    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    public String toString(){
        return id + " " + name + " " + department
                + " " + salary + " " + age;
    }
}
public class Management{
    public static void main(String [] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(101, "Amit", "IT", 75000, 28),
                new Employee(102, "Rahul", "HR", 45000, 35),
                new Employee(103, "Anjali", "Finance", 85000, 32),
                new Employee(104, "Priya", "IT", 95000, 29),
                new Employee(105, "Vikram", "HR", 55000, 42),
                new Employee(106, "Arjun", "Finance", 65000, 38),
                new Employee(107, "Sneha", "IT", 60000, 41),
                new Employee(108, "Karan", "Finance", 110000, 45),
                new Employee(109, "Asha", "HR", 70000, 27),
                new Employee(110, "Rohit", "IT", 50000, 36));
      

    }

}