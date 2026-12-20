package com.jvlcode.spring.boot.demo.repository;


import com.jvlcode.spring.boot.demo.entity.Employee;

import org.springframework.data.jpa.repository.JpaRepository;

public interface    EmployeeRepository
        extends JpaRepository <Employee,Long>{

}
