    package com.stackly.ems.entity;

    import jakarta.persistence.*;
    import lombok.Data;

    @Entity
    @Table(name = "employees")
    @Data
    public class Employee {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private String email;
        private String department;
        private Double salary;
    }