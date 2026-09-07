package com.week2anuj.SpringBootWeek2.repositories;

import com.week2anuj.SpringBootWeek2.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity,Long> {

}
