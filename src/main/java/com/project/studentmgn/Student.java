package com.project.studentmgn;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name="student")
public class Student {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String d;
    private String name;
    @Column(unique = true)
    private String email;
    private Integer age;
    private String gender;
    private String department;
    private Double marks = 0.0;
    private Double attendancePercentage = 0.0;
    private Boolean feesPaid = false;
    private String status = "ACTIVE";
    private String city;
    @Column(unique = true)
    private String phoneNumber;
    
}
