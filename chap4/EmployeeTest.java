package chap4;

import java.io.*;
public class EmployeeTest {
    public static void main(String[] args) {
        
        Employee empOne = new Employee("Jame Smith");
        Employee empTwo = new Employee("Mary Anne");

        empOne.empAge(26);
        empOne.empDesignation("Senior SOftware Engineer");
        empOne.empSalary(1000);
        empOne.printEmployee();

        empTwo.empAge(21);
        empTwo.empDesignation("Software Engineer");
        empTwo.empSalary(500);
        empTwo.printEmployee();

    }
    
}
