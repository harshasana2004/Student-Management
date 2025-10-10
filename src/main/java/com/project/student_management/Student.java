package com.project.student_management;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

@Entity  // tells JPA this class is an entity
@Table(name = "Students")
public class Student {

    @Id  // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First Name cannot be blank")
    @Column(name = "first_name",nullable = false)
    private String FirstName;

    @NotBlank(message = "Last Name cannot be blank")
    @Column(name = "last_name")
    private String LastName;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Please provide valid Email address")
    @Column(name = "email", nullable = false,unique = true)
    private String Email;

    public Student() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }
}
