package com.example;
public class EmployeeSalary {

    public double calculateHRA(double basicSalary) {
        return basicSalary * 0.20;
    }

    public double calculateDA(double basicSalary) {
        return basicSalary * 0.10;
    }

    public double calculateGrossSalary(double basicSalary) {
        return basicSalary + calculateHRA(basicSalary)
                + calculateDA(basicSalary);
    }

    public double calculateNetSalary(double basicSalary) {
        double grossSalary = calculateGrossSalary(basicSalary);
        double tax = grossSalary * 0.05;
        return grossSalary - tax;
    }

    public static void main(String[] args) {
        EmployeeSalary employee = new EmployeeSalary();
        double basicSalary = 30000;

        System.out.println("EMPLOYEE SALARY CALCULATOR");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + employee.calculateHRA(basicSalary));
        System.out.println("DA: " + employee.calculateDA(basicSalary));
        System.out.println("Gross Salary: " + employee.calculateGrossSalary(basicSalary));
        System.out.println("Net Salary: " + employee.calculateNetSalary(basicSalary));
    }
}
