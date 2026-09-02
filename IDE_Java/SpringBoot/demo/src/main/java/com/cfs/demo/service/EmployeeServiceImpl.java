package com.cfs.demo.service;

import com.cfs.demo.entity.Department;
import com.cfs.demo.entity.Employee;
import com.cfs.demo.exception.ResourcesNotFoundException;
import com.cfs.demo.repositary.DepartmentRepositary;
import com.cfs.demo.repositary.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service

public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepositary departmentRepositary;
    //private final Employee employee1;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepositary departmentRepositary ) {
        this.employeeRepository = employeeRepository;
        this.departmentRepositary = departmentRepositary;
    }

    @Override
    public Employee saveEmployee(Map<String, Object> employee, Integer dept_id) {
        Department department = departmentRepositary.findById(dept_id)
                .orElseThrow(()->new ResourcesNotFoundException("please add correct department"));
        String name = employee.getOrDefault("name", "abc").toString();
        String email = employee.getOrDefault("email", "xyz@gmail.com").toString();
        Double salary = (Double) employee.getOrDefault("salary", 3444.9);
        Employee employee1 = new Employee(name,email,salary,department);
//        employee1.setName(name);
//        employee1.setSalary(salary);
//        employee1.setDepartment(department);
//        employee1.setEmail(email);
        return employeeRepository.save(employee1);
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        return employeeRepository.findById(id)
                .orElseThrow(()->new ResourcesNotFoundException("Employee not found with id = "+id));
    }

    @Override
    public Employee updateEmployee(Integer id, Employee employee) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(()->new ResourcesNotFoundException("Employee not found with id = "+id));
        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());

        if(employee.getDepartment()!= null && employee.getDepartment().getId()!=null){
            Department department= departmentRepositary.findById(employee.getDepartment().getId())
                    .orElseThrow(()->new ResourcesNotFoundException("Department not found with id = "+employee.getDepartment().getId()));
            existingEmployee.setDepartment(department);
        }
        return employeeRepository.save(existingEmployee);

    }

    @Override
    public void deleteEmployee(Integer id) {

        Employee employee= employeeRepository.findById(id)
                .orElseThrow(()->new ResourcesNotFoundException("Employee not found with id = "+id));
        employeeRepository.deleteById(id);
        return;
    }
}
