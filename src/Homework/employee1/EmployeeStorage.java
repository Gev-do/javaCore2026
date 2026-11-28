
package Homework.employee1;

import Homework.employee1.exception.EmployeeNotFoundException;
import Homework.employee1.exception.DuplicateEmployeeException;

public class EmployeeStorage {

    private Employee[] employees = new Employee[10];
    private int size = 0;

    public boolean add(Employee employee)
            throws DuplicateEmployeeException {

        try {
            getById(employee.getEmployeeID());

            throw new DuplicateEmployeeException(
                    "Employee already exists!"
            );

        } catch (EmployeeNotFoundException e) {
            // Employee does not exist.
        }

        if (size == employees.length) {
            Employee[] newEmployees =
                    new Employee[employees.length * 2];

            for (int i = 0; i < size; i++) {
                newEmployees[i] = employees[i];
            }

            employees = newEmployees;
        }

        employees[size] = employee;
        size++;

        return true;
    }

    public void printAll() {

        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
            System.out.println("-------------------");
        }
    }

    public Employee getById(String id)
            throws EmployeeNotFoundException {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + id + " not found."
        );
    }

    public void printByCompanyName(String name) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getCompany() != null &&
                    employees[i].getCompany().getName().equalsIgnoreCase(name)) {

                System.out.println(
                        employees[i].getEmployeeID() + " - " +
                                employees[i].getName() + " " +
                                employees[i].getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found.");
        }
    }

    public void printByCompanyId(String id) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getCompany() != null &&
                    employees[i].getCompany().getCompanyId().equals(id)) {

                System.out.println(
                        employees[i].getEmployeeID() + " - " +
                                employees[i].getName() + " " +
                                employees[i].getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found.");
        }
    }

    public void printByStatus(EmployeeStatus status) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getStatus() == status) {
                System.out.println(employees[i]);
                System.out.println("-------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found with this status.");
        }
    }

    public void printByDepartment(Department department) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getDepartment() == department) {
                System.out.println(employees[i]);
                System.out.println("-------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department.");
        }
    }
}
