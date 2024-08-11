// Association
// Bank can have many employees ==> one-to-many 

import java.io.*;
import java.util.*;

// Class 1 - Bank
class Bank {

    // Attributes
    private String bankName;
    private Set<Employee> employees;

    // Constructor 
    public Bank(String bankName) {
        this.bankName = bankName;
    }

    // Methods
    public String getBankName () {
        return this.bankName;
    }

    public void setEmployees (Set<Employee> employees) {
        this.employees = employees;
    }

    public Set<Employee> getEmployees () {
        return this.employees;
    }

}


// Class 2 - Employee
class Employee {

    // Attributes
    private String name;

    // Constructor
    public Employee(String name) {
        this.name = name;
    } 

    // Method
    public String getEmployeeName() {
        return this.name;
    }

}


// Class 3 - Association b/w first 2 classes
// Associated through their objects
public class Main {
    public static void main(String args[]) {
        
        // Creating employee objects
        Employee emp1 = new Employee ("Tanvi");
        Employee emp2 = new Employee ("Meghna");

        // Add employees to set
        Set<Employee> employees = new HashSet<>();
        employees.add(emp1);
        employees.add(emp2);

        // Creating a Bank Object
        Bank bank = new Bank ("DB");

        // Set employees for bank
        bank.setEmployees(employees);

        // Traverse + Display
        for (Employee emp : bank.getEmployees()) {
            System.out.println(emp.getEmployeeName()
                                 + " belongs to "
                                 + bank.getBankName());
        } 
    }
}