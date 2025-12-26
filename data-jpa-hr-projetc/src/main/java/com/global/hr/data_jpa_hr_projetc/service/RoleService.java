package com.global.hr.data_jpa_hr_projetc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.global.hr.data_jpa_hr_projetc.entity.Role;
import com.global.hr.data_jpa_hr_projetc.repostory.RoleRepo;
@Service
public class RoleService {


     @Autowired
    private RoleRepo RoleRepo;

    public Role findbyid(Long id){
        return RoleRepo.findById(id).orElseThrow();//retrurn optional
    }

    public Role insert(Role role){
        return RoleRepo.save(role);

    }
    public Role update(Role role){
        Role current=RoleRepo.findById(role.getId()).orElseThrow();
        current.setName(role.getName());
        return RoleRepo.save(current);
    }

    

     public List<Role> findAll(){
        return RoleRepo.findAll();

    }


        Role findByName(String name){
            return RoleRepo.findByName(name);
        }



}
