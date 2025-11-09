package com.yogi.security.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EmployeeDTO {
//    @JsonProperty("username")
    @JsonProperty("username")
    String name;
    @JsonProperty("age")
    Integer age;
    @JsonProperty("email")
    String email;
    @JsonProperty("address")
    String address;
    @JsonProperty("password")
    String password;
}
