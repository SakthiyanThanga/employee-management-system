package com.stackly.ems.service;

import com.stackly.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final EmployeeRepository repository;

    public DashboardService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Map<String, Object> getDashboardData() {

        Map<String, Object> data = new HashMap<>();

        data.put("totalEmployees", repository.count());
        data.put("minSalary", repository.findMinSalary());
        data.put("maxSalary", repository.findMaxSalary());
        data.put("avgSalary", repository.findAvgSalary());
        data.put("employeesPerDepartment", repository.findEmployeesPerDepartment());

        return data;
    }
}
