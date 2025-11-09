package com.yogi.security.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EmployeeLoginDTO {
    @JsonProperty("username")
    String name;
    @JsonProperty("password")
    String password;
}
