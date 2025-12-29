package com.swagat.ems.service;

import com.swagat.ems.exception.EmployeeNotFoundException;
import com.swagat.ems.model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    @Override
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employees;
    }

    @Override
    public Employee getEmployeeById(int id) throws EmployeeNotFoundException {
        return employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with ID: " + id));
    }

    @Override
    public void updateEmployee(int id, String name, double salary)
            throws EmployeeNotFoundException {

        Employee emp = getEmployeeById(id);
        emp.setName(name);
        emp.setSalary(salary);
    }

    @Override
    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        Employee emp = getEmployeeById(id);
        employees.remove(emp);
    }
}
