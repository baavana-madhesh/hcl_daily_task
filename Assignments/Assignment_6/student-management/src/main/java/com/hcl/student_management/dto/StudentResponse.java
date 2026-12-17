
package com.hcl.student_management.dto;

public class StudentResponse {

    private Long id;
    private String name;
    private String email;
    private String department;
    private Integer age;

    public StudentResponse() {
    }

    public StudentResponse(Long id, String name, String email,
                           String department, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public Integer getAge() {
        return age;
    }
}
