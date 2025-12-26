package com.global.hr.data_jpa_hr_projetc.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.global.hr.data_jpa_hr_projetc.entity.Role;
import com.global.hr.data_jpa_hr_projetc.entity.User;
import com.global.hr.data_jpa_hr_projetc.repostory.UserRepo;
@Service
public class UserService {

     @Autowired
    private UserRepo UserRepo;

    @Autowired
    private RoleService roleService;

    public User findbyid(Long id){
        return UserRepo.findById(id).orElseThrow();//retrurn optional
    }

    public User insert(User user){
        return UserRepo.save(user);

    }
    public User update(User user){
        User current=UserRepo.findById(user.getId()).orElseThrow();
        current.setUsername(user.getUsername());
        current.setPassword(user.getPassword());
        return UserRepo.save(current);
    }

   

     public List<User> findAll(){
        return UserRepo.findAll();

    }
   @Transactional
    public void addRoleForAllUsers(String roleName){

        Role role= roleService.findByName(roleName);
        findAll().forEach(user ->{
            user.addRole(role);
            UserRepo.save(user);
        });


    }

}
