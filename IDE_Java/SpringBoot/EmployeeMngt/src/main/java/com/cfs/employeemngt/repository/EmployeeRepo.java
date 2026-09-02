package com.cfs.employeemngt.repository;

import com.cfs.employeemngt.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

}
