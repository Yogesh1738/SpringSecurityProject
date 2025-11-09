package com.yogi.security;

import com.yogi.security.dto.EmployeeDTO;
import com.yogi.security.dto.EmployeeLoginDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashMap;
import java.util.Map;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtService jwtUtil;



    @Autowired
    Repository repo;
    public ResponseEntity<?> setEmployee(EmployeeDTO emp) {
        Employee employee = new Employee();
        employee.setAge(emp.getAge());
        employee.setName(emp.getName());
        employee.setAddress(emp.getAddress());
        employee.setEmail(emp.getEmail());
        String encodedPassword = passwordEncoder.encode(emp.getPassword());
        employee.setPassword(encodedPassword);
        repo.save(employee);
        return new ResponseEntity<>("user is registered ", HttpStatus.OK);
    }

    public ResponseEntity<?> login(EmployeeLoginDTO emp) {

        Employee employee = repo.findByName(emp.getName());
        if (employee == null) {
            return new ResponseEntity<>("❌ User not found", HttpStatus.UNAUTHORIZED);
        }

        // 2️⃣ Check password
        if (!passwordEncoder.matches(emp.getPassword(), employee.getPassword())) {
            return new ResponseEntity<>("❌ Invalid password", HttpStatus.UNAUTHORIZED);
        }

        // 3️⃣ Create JWT token with extra claims
        String token = jwtUtil.generateToken(employee);

        // 4️⃣ Return success with token
        Map<String, Object> response = new HashMap<>();
        response.put("message", "✅ Login successful");
        response.put("token", "Bearer " + token);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
