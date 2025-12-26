package com.global.hr.data_jpa_hr_projetc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.global.hr.data_jpa_hr_projetc.entity.Department;
import com.global.hr.data_jpa_hr_projetc.repostory.DepartmentRepo;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepo departmentRepo;

    public Department findbyid(Long id){
        return departmentRepo.findById(id).orElseThrow();//retrurn optional
    }

    
    public Department insert(Department dept){
        return departmentRepo.save(dept);

    }
    public Department update(Department dept){
        Department current=departmentRepo.findById(dept.getId()).orElseThrow();
        current.setName(dept.getName());
        
        return departmentRepo.save(current);
    }

    public List<Department>findAll(){
        return departmentRepo.findAll();
    }



}
