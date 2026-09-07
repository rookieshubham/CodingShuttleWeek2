package com.week2anuj.SpringBootWeek2.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data // lombok
@Entity // jakarta
@Table(name = "employee_details")
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String Email;
    private Boolean isActive;
}
