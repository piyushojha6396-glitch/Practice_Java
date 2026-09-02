package com.cfs.demo.service;

import com.cfs.demo.entity.Department;
import com.cfs.demo.exception.ResourcesNotFoundException;
import com.cfs.demo.repositary.DepartmentRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service

public class DepartmentServiceImpl implements DepartmentService{

    //@Autowired
    private final DepartmentRepositary departmentRepositary;

    public DepartmentServiceImpl(DepartmentRepositary departmentRepositary) {
        this.departmentRepositary = departmentRepositary;
    }


    @Override
    public Department saveDepartment(Department department) {
        return departmentRepositary.save(department);
    }

    @Override
    public List<Department> getAllDepartment() {
        return departmentRepositary.findAll();
    }

    @Override
    public Department getDepartmentById(Integer id) {
        return departmentRepositary.findById(id)
        .orElseThrow(()->new ResourcesNotFoundException("Department not found with id = "+id));

    }
}
