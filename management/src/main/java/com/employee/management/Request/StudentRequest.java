package com.employee.management.Request;

import com.employee.management.Response.UserRole;
import lombok.Data;

@Data
public class StudentRequest {
    private long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private UserRole role;
    private UserRole userRole = UserRole.STUDENT;
    private AddressDTO address;
}
