package com.global.hr.data_jpa_hr_projetc.config;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.global.hr.data_jpa_hr_projetc.entity.Role;
import com.global.hr.data_jpa_hr_projetc.entity.User;
import com.global.hr.data_jpa_hr_projetc.service.RoleService;
import com.global.hr.data_jpa_hr_projetc.service.UserService;
@Component
public class AppStartUp implements CommandLineRunner{


    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Override
    public void run(String... args) throws Exception {


        if(userService.findAll().isEmpty()){

        //creatte roles
        Role role1=new Role();
        role1.setName("admin");

        Role role2=new Role();
        role2.setName("regular user");

        roleService.insert(role1);

        roleService.insert(role2);

        Set<Role>adminRoles=new HashSet<>();
        adminRoles.add(role1);
        
        Set<Role>userRoles=new HashSet<>();
        userRoles.add(role2);

        //create users
        User user1=new User();
        user1.setUsername("admin");
        user1.setPassword("123");
        user1.setRoles(adminRoles);
        
        userService.insert(user1);


        User user2=new User();
        user2.setUsername("user");
        user2.setPassword("123");
        user2.setRoles(userRoles);
        userService.insert(user2);
        }

    }

}
