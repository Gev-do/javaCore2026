package Homework.employee1;

import java.util.Scanner;

public class EmployeeDemo {

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            CompanyStorage companyStorage = new CompanyStorage();
            EmployeeStorage employeeStorage = new EmployeeStorage();

            int command;

            do {

                System.out.println("\n========== EMPLOYEE MANAGEMENT ==========");
                System.out.println("0 - EXIT");
                System.out.println("1 - ADD EMPLOYEE");
                System.out.println("2 - PRINT ALL EMPLOYEES");
                System.out.println("3 - SEARCH EMPLOYEE BY ID");
                System.out.println("4 - SEARCH EMPLOYEES BY COMPANY NAME");
                System.out.println("5 - ADD COMPANY");
                System.out.println("6 - PRINT ALL COMPANIES");
                System.out.println("7 - SEARCH COMPANY BY ID");
                System.out.println("8 - PRINT EMPLOYEES BY COMPANY ID");
                System.out.println("9 - CHANGE EMPLOYEE COMPANY");
                System.out.println("10 - PRINT EMPLOYEE COMPANY");
                System.out.println("=========================================");

                System.out.print("Choose command: ");
                String input = scanner.nextLine();

                try {
                    command = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    command = -1;
                }

                switch (command) {

                    case 0:
                        System.out.println("Program finished!");
                        break;

                    case 1:

                        System.out.print("Enter employee name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter employee surname: ");
                        String surname = scanner.nextLine();

                        System.out.print("Enter employee ID: ");
                        String employeeID = scanner.nextLine();

                        System.out.print("Enter employee salary: ");
                        int salary;

                        try {
                            salary = Integer.parseInt(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid salary!");
                            break;
                        }

                        System.out.print("Enter employee position: ");
                        String position = scanner.nextLine();

                        System.out.print("Enter company ID: ");
                        String companyID = scanner.nextLine();

                        Company employeeCompany = companyStorage.getById(companyID);

                        if (employeeCompany == null) {
                            System.out.println("Company with ID " + companyID + " not found.");
                            System.out.println("Please add the company first.");
                        } else {

                            Employee employee = new Employee(
                                    name,
                                    surname,
                                    employeeID,
                                    salary,
                                    employeeCompany,
                                    position
                            );

                            if (employeeStorage.add(employee)) {
                                System.out.println("Employee successfully added!");
                            }
                        }

                        break;

                    case 2:

                        employeeStorage.printAll();

                        break;

                    case 3:

                        System.out.print("Enter employee ID: ");
                        String searchEmployeeID = scanner.nextLine();

                        Employee foundEmployee = employeeStorage.getById(searchEmployeeID);

                        if (foundEmployee != null) {
                            System.out.println("Employee found:");
                            System.out.println(foundEmployee);
                        } else {
                            System.out.println("Employee not found.");
                        }

                        break;

                    case 4:

                        System.out.print("Enter company name: ");
                        String searchCompanyName = scanner.nextLine();

                        employeeStorage.printByCompanyName(searchCompanyName);

                        break;

                    case 5:

                        System.out.print("Enter company ID: ");
                        String newCompanyID = scanner.nextLine();

                        System.out.print("Enter company name: ");
                        String companyName = scanner.nextLine();

                        System.out.print("Enter industry: ");
                        String industry = scanner.nextLine();

                        System.out.print("Enter country: ");
                        String country = scanner.nextLine();

                        Company company = new Company(
                                newCompanyID,
                                companyName,
                                industry,
                                country
                        );

                        if (companyStorage.add(company)) {
                            System.out.println("Company successfully added!");
                        }

                        break;

                    case 6:

                        companyStorage.printAll();

                        break;

                    case 7:

                        System.out.print("Enter company ID: ");
                        String searchCompanyID = scanner.nextLine();

                        Company foundCompany = companyStorage.getById(searchCompanyID);

                        if (foundCompany != null) {
                            System.out.println("Company found:");
                            System.out.println(foundCompany);
                        } else {
                            System.out.println("Company not found.");
                        }

                        break;

                    case 8:

                        System.out.print("Enter company ID: ");
                        String companyId = scanner.nextLine();

                        Company selectedCompany = companyStorage.getById(companyId);

                        if (selectedCompany != null) {
                            System.out.println("Company: " + selectedCompany.getName());
                            System.out.println("Employees:");

                            employeeStorage.printByCompanyId(companyId);
                        } else {
                            System.out.println("Company not found.");
                        }

                        break;

                    case 9:

                        System.out.print("Enter employee ID: ");
                        String changeEmployeeID = scanner.nextLine();

                        Employee employeeToChange = employeeStorage.getById(changeEmployeeID);

                        if (employeeToChange == null) {
                            System.out.println("Employee not found.");
                            break;
                        }

                        System.out.println(
                                "Current company: " +
                                        employeeToChange.getCompany().getName()
                        );

                        System.out.print("Enter new company ID: ");
                        String newCompanyId = scanner.nextLine();

                        Company newCompany = companyStorage.getById(newCompanyId);

                        if (newCompany != null) {

                            employeeToChange.setCompany(newCompany);

                            System.out.println("Employee company successfully changed!");
                            System.out.println("New company: " + newCompany.getName());

                        } else {
                            System.out.println("Company not found. Company was not changed.");
                        }

                        break;

                    case 10:

                        System.out.print("Enter employee ID: ");
                        String printEmployeeID = scanner.nextLine();

                        Employee employeeInfo = employeeStorage.getById(printEmployeeID);

                        if (employeeInfo != null) {

                            Company employeeInfoCompany = employeeInfo.getCompany();

                            System.out.println("Employee: " +
                                    employeeInfo.getName() + " " +
                                    employeeInfo.getSurname());

                            System.out.println("Company information:");
                            System.out.println(employeeInfoCompany);

                        } else {
                            System.out.println("Employee not found.");
                        }

                        break;

                    default:

                        System.out.println("Invalid command! Try again.");

                }

            } while (command != 0);

            scanner.close();
        }
    }