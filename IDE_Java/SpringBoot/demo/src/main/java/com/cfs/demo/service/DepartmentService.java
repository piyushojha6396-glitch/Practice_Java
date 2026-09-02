package com.cfs.demo.service;

import com.cfs.demo.entity.Department;

import java.util.List;

public interface DepartmentService {
    Department saveDepartment(Department department);
    List<Department> getAllDepartment();
    Department getDepartmentById(Integer id);
}
