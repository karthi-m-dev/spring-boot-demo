package com.jvlcode.spring.boot.demo.service;

import com.jvlcode.spring.boot.demo.entity.Employee;
import com.jvlcode.spring.boot.demo.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    public EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CREATE
    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    // READ ALL
    public List<Employee> findAllEmployees(){
        return employeeRepository.findAll();
    }

    // READ BY ID
    public Employee  findEmployeeById(Long id){
        return employeeRepository.findById(id).get();
    }

    //UPDATE
    public Employee updateEmployee(Long id,Employee updatedEmployee){
        Employee employee=employeeRepository.findById(id).get();
        employee.setName(updatedEmployee.getName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setSalary(updatedEmployee.getSalary());
         return employeeRepository.save(employee);
    }

    //DELETE
    public void deleteEmployee(Long id){
        employeeRepository.deleteById(id);
    }
}
