package com.global.hr.data_jpa_hr_projetc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.global.hr.data_jpa_hr_projetc.entity.Department;
import com.global.hr.data_jpa_hr_projetc.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;


    @GetMapping( "/{id}")
    public Department findbyid(@PathVariable Long id){
        return departmentService.findbyid(id);
    }

    @PostMapping
    public Department insert(@RequestBody Department dept){
        return departmentService.insert(dept);

    }

    @PutMapping
    public Department update(@RequestBody Department dept){
        
        return departmentService.update(dept);
    }
    @GetMapping
    public List<Department>findAll(){
        return departmentService.findAll();
    }

}
