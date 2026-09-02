package com.cfs.demo.controller;

import com.cfs.demo.entity.Employee;
import com.cfs.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @PostMapping("/department")
    public Employee saveEmployee(@RequestBody Map<String, Object> employee){
        Integer dept_id = (Integer) employee.getOrDefault("dept_id", 1);
        return employeeService.saveEmployee(employee, dept_id);
    }

    @GetMapping
    public List<Employee> getAllEmployee(){
        return employeeService.getAllEmployee();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id){
        return employeeService.getEmployeeById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteEmploye(@PathVariable Integer id){
        employeeService.deleteEmployee(id);
    }
    //Piyush tereko Isme update v krna h ok na...
    // Update wala functionality v add krna h...



}
