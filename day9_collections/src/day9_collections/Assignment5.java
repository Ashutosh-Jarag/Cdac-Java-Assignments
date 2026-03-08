package day9_collections;
import java.util.*;

class Employee1 {
    private int id;
    private String name;
    public double salary;

    public Employee1(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

class ascSalary implements Comparator<Employee1> {
    public int compare(Employee1 e1, Employee1 e2) {
        if (e1.salary > e2.salary) return 1;
        else if (e1.salary < e2.salary) return -1;
        return 0;
    }
}

class descSalary implements Comparator<Employee1> {  
    public int compare(Employee1 e1, Employee1 e2) {
        if (e1.salary > e2.salary) return -1;
        else if (e1.salary < e2.salary) return 1;
        return 0;
    }
}

public class Assignment5 {
    public static void main(String[] args) {

        TreeSet<Employee1> ascSet = new TreeSet<>(new ascSalary());
        ascSet.add(new Employee1(1, "Raju",   500000));
        ascSet.add(new Employee1(2, "Virat",   60000));
        ascSet.add(new Employee1(3, "Rohit",   55000));
        ascSet.add(new Employee1(4, "Aman",   200000));
        ascSet.add(new Employee1(5, "Sachin", 750000));

        System.out.println("=== ASCENDING ORDER ===");
        for (Employee1 e : ascSet) {
            System.out.println(e);
        }

        TreeSet<Employee1> descSet = new TreeSet<>(new descSalary());  
        descSet.add(new Employee1(1, "Raju",   500000));
        descSet.add(new Employee1(2, "Virat",   60000));
        descSet.add(new Employee1(3, "Rohit",   55000));
        descSet.add(new Employee1(4, "Aman",   200000));
        descSet.add(new Employee1(5, "Sachin", 750000));

        System.out.println("\n=== DESCENDING ORDER ===");
        for (Employee1 e : descSet) {
            System.out.println(e);
        }
    }
}