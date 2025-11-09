package com.yogi.security;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<Employee, Integer> {
    Employee findByName(String name);
}
