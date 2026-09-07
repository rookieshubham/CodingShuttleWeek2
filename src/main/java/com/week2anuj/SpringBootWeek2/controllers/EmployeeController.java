package com.week2anuj.SpringBootWeek2.controllers;

import com.week2anuj.SpringBootWeek2.services.EmployeeService;
import com.week2anuj.SpringBootWeek2.dto.EmployeeDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/v1")
public class EmployeeController {

    private final EmployeeService employeeService;

    private EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @GetMapping("/")
    public List<EmployeeDto> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping("/employee")
    public EmployeeDto getEmployeeById(@RequestParam(required = false,name="employeeId") Long id){
        return employeeService.getEmployeeById(id);
    }

    @PostMapping("/employee")
    public EmployeeDto postEmployee(@RequestParam EmployeeDto employeeDto){
        return employeeService.postEmployee(employeeDto);
    }

    @PutMapping("/employee")
    public EmployeeDto updateEmployee(@RequestParam EmployeeDto employeeDto,@RequestParam Long id){
        return employeeService.updateEmployee(employeeDto,id);
    }

//    @PatchMapping("/employee")
//    public EmployeeDto partialUpdateEmployee(){
//
//    }

    @DeleteMapping("/employee/{id}")
    public Boolean deleteEmployeeById(@PathVariable Long id){
        return employeeService.deleteEmployeeById(id);
    }
}
