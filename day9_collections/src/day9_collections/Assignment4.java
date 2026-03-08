package day9_collections;

import java.util.*;

class Employee implements Comparable<Employee> {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() { return salary; }

    @Override
    public int compareTo(Employee o) {
        if (this.salary > o.salary) return 1;
        else if (this.salary < o.salary) return -1;
        return 0;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Salary: " + salary;
    }
}

public class Assignment4 {
    public static void main(String[] args) {

        TreeSet<Employee> ascSet = new TreeSet<>();
        ascSet.add(new Employee(1, "Raju",   500000));
        ascSet.add(new Employee(2, "Virat",   60000));
        ascSet.add(new Employee(3, "Rohit",   55000));
        ascSet.add(new Employee(4, "Aman",   200000));
        ascSet.add(new Employee(5, "Sachin", 750000));

        System.out.println("=== ASCENDING ORDER (Low to High Salary) ===");
        for (Employee e : ascSet) {
            System.out.println(e);
        }

        TreeSet<Employee> descSet = new TreeSet<>(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                if (e1.getSalary() > e2.getSalary()) return -1;  // reversed
                else if (e1.getSalary() < e2.getSalary()) return 1;
                return 0;
            }
        });

        descSet.add(new Employee(1, "Raju",   500000));
        descSet.add(new Employee(2, "Virat",   60000));
        descSet.add(new Employee(3, "Rohit",   55000));
        descSet.add(new Employee(4, "Aman",   200000));
        descSet.add(new Employee(5, "Sachin", 750000));

        System.out.println("\n=== DESCENDING ORDER (High to Low Salary) ===");
        for (Employee e : descSet) {
            System.out.println(e);
        }
    }
}