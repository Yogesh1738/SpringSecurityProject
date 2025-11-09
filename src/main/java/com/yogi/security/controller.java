package com.yogi.security;


//import com.yogi.security.dto.Employee;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yogi.security.dto.EmployeeDTO;
import com.yogi.security.dto.EmployeeLoginDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {

    @Autowired
    Service service;

    @Autowired
    Temp temp;
    @PostMapping("/login")
    ResponseEntity<?> base(@RequestBody EmployeeLoginDTO emp)
    {
        return service.login(emp);

    }

    @GetMapping("/temp")
    Integer func()
    {
        return temp.age;
    }


    @PostMapping("/signup")
    ResponseEntity<?> signup(@RequestBody  EmployeeDTO emp) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        String value = mapper.writeValueAsString(emp);
        System.out.println("data is " + value);
      return  service.setEmployee(emp);

    }


}
