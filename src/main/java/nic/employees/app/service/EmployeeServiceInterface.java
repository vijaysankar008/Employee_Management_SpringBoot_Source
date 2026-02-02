package nic.employees.app.service;

import java.util.List;

import org.springframework.stereotype.Repository;

import nic.employees.app.entity.Employee;

@Repository
public interface EmployeeServiceInterface{
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);
    Employee updateEmployee(Long id, Employee employee);
    void deleteEmployee(Long id);

}