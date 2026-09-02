package com.cfs.demo.repositary;

import com.cfs.demo.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepositary extends JpaRepository<Department,Integer> {
}
