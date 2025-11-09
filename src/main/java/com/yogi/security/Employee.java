package com.yogi.security;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "EmployeeData")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Integer EmpId;
    String name;
    Integer age;
    String email;
    String address;
    String password;
}
