package nic.employees.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nic.employees.app.entity.Employee;

@Repository
public interface  EmployeeRepository extends JpaRepository<Employee, Long> {
}
