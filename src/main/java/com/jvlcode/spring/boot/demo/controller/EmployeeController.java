package com.jvlcode.spring.boot.demo.controller;

import com.jvlcode.spring.boot.demo.entity.Employee;
import com.jvlcode.spring.boot.demo.service.EmployeeService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    //CREATE
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeService.createEmployee(employee);
    }

    //READ ALL
    @GetMapping
    public List<Employee> getAllEmployees(){
        return employeeService.findAllEmployees();
    }

    //READ BY ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id){
        return employeeService.findEmployeeById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        return employeeService.updateEmployee(id, employee);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return "Employee deleted successfully";
    }

}
