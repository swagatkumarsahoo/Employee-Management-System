package com.swagat.ems.service;

import com.swagat.ems.exception.EmployeeNotFoundException;
import com.swagat.ems.model.Employee;
import java.util.List;

public interface EmployeeService {

    void addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(int id) throws EmployeeNotFoundException;

    void updateEmployee(int id, String name, double salary)
            throws EmployeeNotFoundException;

    void deleteEmployee(int id) throws EmployeeNotFoundException;
}
