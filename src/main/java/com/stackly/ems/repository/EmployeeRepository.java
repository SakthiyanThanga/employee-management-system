package com.stackly.ems.repository;

import com.stackly.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Salary stats
    @Query("SELECT MIN(e.salary) FROM Employee e")
    Double findMinSalary();

    @Query("SELECT MAX(e.salary) FROM Employee e")
    Double findMaxSalary();

    @Query("SELECT AVG(e.salary) FROM Employee e")
    Double findAvgSalary();

    // Employees per department
    @Query("SELECT e.department AS department, COUNT(e) AS count FROM Employee e GROUP BY e.department")
    List<Map<String, Object>> findEmployeesPerDepartment();
}
