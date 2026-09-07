package com.week2anuj.SpringBootWeek2.services;

import com.week2anuj.SpringBootWeek2.entities.EmployeeEntity;
import com.week2anuj.SpringBootWeek2.dto.EmployeeDto;
import com.week2anuj.SpringBootWeek2.repositories.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    public ModelMapper modelMapper;
    public final EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public EmployeeDto getEmployeeById(Long id) {
        EmployeeEntity employeeEntity = employeeRepo.findById(id).orElse(null);
//        ModelMapper modelMapper = new ModelMapper();
//        return modelMapper.map(employeeEntity,EmployeeDto.class);
        return new EmployeeDto(employeeEntity.getId(),employeeEntity.getName(),employeeEntity.getEmail(),employeeEntity.getIsActive());
    }

    public List<EmployeeDto> getAllEmployees() {
        List<EmployeeEntity> employeeEntities = employeeRepo.findAll();
        ModelMapper modelMapper1 = new ModelMapper();
        return employeeEntities.stream()
                .map(employeeEntity -> modelMapper1.map(employeeEntity,EmployeeDto.class))
                .toList();
    }

    public EmployeeDto postEmployee(EmployeeDto employeeDto) {
        EmployeeEntity employeeEntity = modelMapper.map(employeeDto,EmployeeEntity.class);
        EmployeeEntity savedEmployee = employeeRepo.save(employeeEntity);
        return modelMapper.map(savedEmployee,EmployeeDto.class);

    }

    public Boolean deleteEmployeeById(Long id) {
        employeeRepo.deleteById(id);
        return true;
    }

    public EmployeeDto updateEmployee(EmployeeDto employeeDto,Long id) {
        isEmployeePresent(id);
        EmployeeEntity employeeEntity = modelMapper.map(employeeDto,EmployeeEntity.class);
        employeeEntity.setId(id);
        EmployeeEntity savedEntity = employeeRepo.save(employeeEntity);
        return modelMapper.map(savedEntity,EmployeeDto.class);
    }

    public Boolean isEmployeePresent(Long id){
        Boolean exist = employeeRepo.existsById(id);
        if (!exist) return false;
        return true;
    }
}
