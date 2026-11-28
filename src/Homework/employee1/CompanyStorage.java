
package Homework.employee1;

import Homework.employee1.exception.CompanyNotFoundException;
import Homework.employee1.exception.DuplicateEmployeeException;

public class CompanyStorage {

    private Company[] companies = new Company[10];
    private int size = 0;

    public boolean add(Company company)
            throws DuplicateEmployeeException {

        try {
            getById(company.getCompanyId());

            throw new DuplicateEmployeeException(
                    "Company already exists!"
            );

        } catch (CompanyNotFoundException e) {
            // Company does not exist.
        }

        if (size == companies.length) {
            Company[] newCompanies =
                    new Company[companies.length * 2];

            for (int i = 0; i < size; i++) {
                newCompanies[i] = companies[i];
            }

            companies = newCompanies;
        }

        companies[size] = company;
        size++;

        return true;
    }

    public void printAll() {

        if (size == 0) {
            System.out.println("No companies found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(companies[i]);
            System.out.println("-------------------");
        }
    }

    public Company getById(String id)
            throws CompanyNotFoundException {

        for (int i = 0; i < size; i++) {

            if (companies[i].getCompanyId().equals(id)) {
                return companies[i];
            }
        }

        throw new CompanyNotFoundException(
                "Company with ID " + id + " not found."
        );
    }
}
