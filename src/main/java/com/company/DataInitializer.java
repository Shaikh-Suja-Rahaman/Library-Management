package com.company;

import com.company.entity.Department;
import com.company.entity.Employee;
import com.company.repository.DepartmentRepository;
import com.company.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    @Autowired
    public DataInitializer(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Populate 10 Departments
        Department d1 = departmentRepository.save(new Department("HR", "New York", 1990, "Handles human resources and employee relations."));
        Department d2 = departmentRepository.save(new Department("Engineering", "San Francisco", 2005, "Core software development and infrastructure."));
        Department d3 = departmentRepository.save(new Department("Sales", "Chicago", 1995, "B2B and B2C sales division."));
        Department d4 = departmentRepository.save(new Department("Marketing", "London", 2000, "Global marketing and brand management."));
        Department d5 = departmentRepository.save(new Department("Finance", "Boston", 1992, "Financial planning, payroll, and accounting."));
        Department d6 = departmentRepository.save(new Department("Legal", "Washington DC", 2001, "Legal compliance, intellectual property, and contracts."));
        Department d7 = departmentRepository.save(new Department("Operations", "Dallas", 1998, "Day-to-day business operations and logistics."));
        Department d8 = departmentRepository.save(new Department("IT Support", "Austin", 2010, "Internal IT support, networks, and hardware."));
        Department d9 = departmentRepository.save(new Department("R&D", "Seattle", 2012, "Research and new product development."));
        Department d10 = departmentRepository.save(new Department("Customer Support", "Denver", 2008, "24/7 customer assistance and success."));

        // Populate 10 Employees
        employeeRepository.save(new Employee("Alice Smith", "HR Manager", 2015, "alice.smith@company.com", 85000, d1));
        employeeRepository.save(new Employee("Bob Johnson", "Senior Engineer", 2018, "bob.johnson@company.com", 120000, d2));
        employeeRepository.save(new Employee("Charlie Brown", "Software Engineer", 2021, "charlie.brown@company.com", 95000, d2));
        employeeRepository.save(new Employee("Diana Prince", "Sales Director", 2016, "diana.prince@company.com", 110000, d3));
        employeeRepository.save(new Employee("Evan Davis", "Marketing Lead", 2019, "evan.davis@company.com", 90000, d4));
        employeeRepository.save(new Employee("Fiona Clark", "Financial Analyst", 2020, "fiona.clark@company.com", 80000, d5));
        employeeRepository.save(new Employee("George Miller", "Legal Counsel", 2017, "george.miller@company.com", 105000, d6));
        employeeRepository.save(new Employee("Hannah Wilson", "Operations Manager", 2014, "hannah.wilson@company.com", 95000, d7));
        employeeRepository.save(new Employee("Ian Taylor", "IT Support Spec", 2022, "ian.taylor@company.com", 65000, d8));
        employeeRepository.save(new Employee("Julia Evans", "Research Scientist", 2020, "julia.evans@company.com", 115000, d9));

        System.out.println("✅ Sample data loaded: 10 departments and 10 employees.");
    }
}
