package com.cfs.demo.service;

import com.cfs.demo.entity.Employee;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface EmployeeService {
    Employee saveEmployee(Map<String, Object> employee, Integer dept_id);
    List<Employee> getAllEmployee();
    Employee getEmployeeById(Integer id);
    Employee updateEmployee(Integer id, Employee employee);
    void deleteEmployee(Integer id);
}
