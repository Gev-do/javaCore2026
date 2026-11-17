package Homework.employee1;

public class EmployeeStorage {

        private Employee[] employees = new Employee[10];
        private int size = 0;

        public boolean add(Employee employee) {

            if (getById(employee.getEmployeeID()) != null) {
                System.out.println("Employee already exists!");
                return false;
            }

            if (size == employees.length) {
                Employee[] newEmployees = new Employee[employees.length * 2];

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

        public Employee getById(String id) {

            for (int i = 0; i < size; i++) {

                if (employees[i].getEmployeeID().equals(id)) {
                    return employees[i];
                }
            }

            return null;
        }

        public void printByCompanyName(String name) {

            boolean found = false;

            for (int i = 0; i < size; i++) {

                if (employees[i].getCompany().getName().equalsIgnoreCase(name)) {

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

                if (employees[i].getCompany().getCompanyId().equals(id)) {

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
    }
