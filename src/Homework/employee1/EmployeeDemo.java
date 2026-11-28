
package Homework.employee1;

import Homework.employee1.exception.EmployeeNotFoundException;
import Homework.employee1.exception.CompanyNotFoundException;
import Homework.employee1.exception.DuplicateEmployeeException;
import Homework.employee1.exception.InvalidSalaryException;

import java.util.Scanner;

public class EmployeeDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        EmployeeStorage employeeStorage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();

        boolean isRunning = true;

        while (isRunning) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("0. EXIT");
            System.out.println("1. ADD EMPLOYEE");
            System.out.println("2. PRINT ALL EMPLOYEES");
            System.out.println("3. SEARCH EMPLOYEE BY ID");
            System.out.println("4. SEARCH EMPLOYEES BY COMPANY NAME");
            System.out.println("5. ADD COMPANY");
            System.out.println("6. PRINT ALL COMPANIES");
            System.out.println("7. SEARCH COMPANY BY ID");
            System.out.println("8. PRINT EMPLOYEES BY COMPANY ID");
            System.out.println("9. CHANGE EMPLOYEE COMPANY");
            System.out.println("10. PRINT EMPLOYEE COMPANY");
            System.out.println("11. CHANGE EMPLOYEE STATUS");
            System.out.println("12. SEARCH EMPLOYEES BY STATUS");
            System.out.println("13. SEARCH EMPLOYEES BY DEPARTMENT");
            System.out.println("14. CHANGE EMPLOYEE SALARY");
            System.out.println("15. PRINT AVAILABLE STATUSES");
            System.out.println("16. PRINT AVAILABLE DEPARTMENTS");

            System.out.print("\nChoose an option: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            try {

                switch (option) {

                    case 0:
                        isRunning = false;
                        System.out.println("Program finished.");
                        break;

                    case 1:
                        System.out.print("Enter name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter surname: ");
                        String surname = scanner.nextLine();

                        System.out.print("Enter employee ID: ");
                        String employeeID = scanner.nextLine();

                        System.out.print("Enter salary: ");
                        int salary = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter position: ");
                        String position = scanner.nextLine();

                        System.out.print("Enter company ID: ");
                        String companyID = scanner.nextLine();

                        Company employeeCompany =
                                companyStorage.getById(companyID);

                        System.out.println("Available departments:");
                        for (Department department : Department.values()) {
                            System.out.println(department);
                        }

                        System.out.print("Enter department: ");
                        Department department = Department.valueOf(
                                scanner.nextLine().toUpperCase()
                        );

                        Employee employee = new Employee(
                                name,
                                surname,
                                employeeID,
                                salary,
                                employeeCompany,
                                position,
                                department
                        );

                        employeeStorage.add(employee);

                        System.out.println("Employee added successfully.");
                        break;

                    case 2:
                        employeeStorage.printAll();
                        break;

                    case 3:
                        System.out.print("Enter employee ID: ");
                        String searchEmployeeID = scanner.nextLine();

                        Employee foundEmployee =
                                employeeStorage.getById(searchEmployeeID);

                        System.out.println(foundEmployee);
                        break;

                    case 4:
                        System.out.print("Enter company name: ");
                        String companyName = scanner.nextLine();

                        employeeStorage.printByCompanyName(companyName);
                        break;

                    case 5:
                        System.out.print("Enter company ID: ");
                        String newCompanyID = scanner.nextLine();

                        System.out.print("Enter company name: ");
                        String newCompanyName = scanner.nextLine();

                        System.out.print("Enter industry: ");
                        String industry = scanner.nextLine();

                        System.out.print("Enter country: ");
                        String country = scanner.nextLine();

                        Company company = new Company(
                                newCompanyID,
                                newCompanyName,
                                industry,
                                country
                        );

                        companyStorage.add(company);

                        System.out.println("Company added successfully.");
                        break;

                    case 6:
                        companyStorage.printAll();
                        break;

                    case 7:
                        System.out.print("Enter company ID: ");
                        String searchCompanyID = scanner.nextLine();

                        Company foundCompany =
                                companyStorage.getById(searchCompanyID);

                        System.out.println(foundCompany);
                        break;

                    case 8:
                        System.out.print("Enter company ID: ");
                        String employeeCompanyID = scanner.nextLine();

                        companyStorage.getById(employeeCompanyID);

                        employeeStorage.printByCompanyId(employeeCompanyID);
                        break;

                    case 9:
                        System.out.print("Enter employee ID: ");
                        String changeEmployeeID = scanner.nextLine();

                        Employee employeeToChange =
                                employeeStorage.getById(changeEmployeeID);

                        System.out.print("Enter new company ID: ");
                        String newCompanyId = scanner.nextLine();

                        Company newCompany =
                                companyStorage.getById(newCompanyId);

                        employeeToChange.setCompany(newCompany);

                        System.out.println("Company changed successfully.");
                        break;

                    case 10:
                        System.out.print("Enter employee ID: ");
                        String employeeIDForCompany = scanner.nextLine();

                        Employee employeeInfo =
                                employeeStorage.getById(employeeIDForCompany);

                        System.out.println(employeeInfo.getCompany());
                        break;

                    case 11:
                        System.out.print("Enter employee ID: ");
                        String statusEmployeeID = scanner.nextLine();

                        Employee statusEmployee =
                                employeeStorage.getById(statusEmployeeID);

                        System.out.println("Available statuses:");

                        for (EmployeeStatus status : EmployeeStatus.values()) {
                            System.out.println(status);
                        }

                        System.out.print("Enter new status: ");
                        EmployeeStatus newStatus = EmployeeStatus.valueOf(
                                scanner.nextLine().toUpperCase()
                        );

                        statusEmployee.setStatus(newStatus);

                        System.out.println("Status changed successfully.");
                        break;

                    case 12:
                        System.out.println("Available statuses:");

                        for (EmployeeStatus status : EmployeeStatus.values()) {
                            System.out.println(status);
                        }

                        System.out.print("Enter status: ");
                        EmployeeStatus searchStatus = EmployeeStatus.valueOf(
                                scanner.nextLine().toUpperCase()
                        );

                        employeeStorage.printByStatus(searchStatus);
                        break;

                    case 13:
                        System.out.println("Available departments:");

                        for (Department dep : Department.values()) {
                            System.out.println(dep);
                        }

                        System.out.print("Enter department: ");
                        Department searchDepartment = Department.valueOf(
                                scanner.nextLine().toUpperCase()
                        );

                        employeeStorage.printByDepartment(searchDepartment);
                        break;

                    case 14:
                        System.out.print("Enter employee ID: ");
                        String salaryEmployeeID = scanner.nextLine();

                        Employee salaryEmployee =
                                employeeStorage.getById(salaryEmployeeID);

                        System.out.print("Enter new salary: ");
                        int newSalary = scanner.nextInt();
                        scanner.nextLine();

                        salaryEmployee.setSalary(newSalary);

                        System.out.println("Salary changed successfully.");
                        break;

                    case 15:
                        System.out.println("Available employee statuses:");

                        for (EmployeeStatus status : EmployeeStatus.values()) {
                            System.out.println(status);
                        }
                        break;

                    case 16:
                        System.out.println("Available departments:");

                        for (Department dep : Department.values()) {
                            System.out.println(
                                    dep + " - " + dep.getDescription()
                            );
                        }
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (EmployeeNotFoundException |
                     CompanyNotFoundException |
                     DuplicateEmployeeException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InvalidSalaryException e) {

                System.out.println("Salary error: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("Invalid input. Please check your entered value.");

            } finally {

                System.out.println("Operation finished.");
            }
        }

        scanner.close();
    }
}
