package com.example.CrudDemo01.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Entity
@Table(name = "student")
@Getter
@Setter
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long id;

    @NotBlank

    private String name;

    @JsonIgnore
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be a valid email address")
    private String email;

    @JsonIgnore
    @NotBlank(message = "Phone number is required")
    @Size(max = 10,min = 10, message = "Phone number must be at most 10 digits")
    private String phone;

    @JsonBackReference
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Address> addressList;
}
