package com.global.hr.data_jpa_hr_projetc.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity
@Table(name = "hr_employees")
public class Employee {
    @Id
    @Column(name = "emb_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     
    @Column(name = "emb_name")
    private String name;

    private Double salary;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "department_id",referencedColumnName = "id")
    //@JsonIgnore
     private Department department; 
      
    @OneToOne(cascade = CascadeType.ALL)//if i add employee in parent will be added automatic in child user
    @JoinColumn(name = "user_id")
    private User user;

    
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public Department getDepartment() {
        return department;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Double getSalary() {
        return salary;
    }
    public void setSalary(Double salary) {
        this.salary = salary;
    }
    






}
