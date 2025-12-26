package com.global.hr.data_jpa_hr_projetc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.global.hr.data_jpa_hr_projetc.entity.Employee;
import com.global.hr.data_jpa_hr_projetc.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;


    @GetMapping( "/{id}")
    public Employee findbyid(@PathVariable Long id){
        return employeeService.findbyid(id);
    }

    @PostMapping
    public Long insert(@RequestBody Employee emp){

        Employee inserted=employeeService.insert(emp);


        return inserted.getId();

    }

    @PutMapping
    public Employee update(@RequestBody Employee emp){
        
        return employeeService.update(emp);
    }
      

     @GetMapping("/department/{deptId}")

    public List<Employee> findByDepartmentId(@PathVariable Long deptId){
        return employeeService.findByDepartmentId(deptId);
       }

       @GetMapping("/emp-dept")
       public List <Employee> findByNameAndDepartmentName(@RequestParam String empname,@RequestParam String deptName){
         return employeeService.findByNameAndDepartmentName( empname, deptName);
         }

         @GetMapping("/count-emp-dept")
       public List <Employee> countByNameAndDepartmentName(@RequestParam String empname,@RequestParam String deptName){
         return employeeService.countByNameAndDepartmentName( empname, deptName);
         }

          @DeleteMapping("/emp-dept")
       public List <Employee> deleteByNameAndDepartmentName(@RequestParam String empname,@RequestParam String deptName){
         return employeeService.deleteByNameAndDepartmentName( empname, deptName);
         }

         @GetMapping("/filter") 
         public ResponseEntity<?> filter(@RequestParam String name,@RequestParam int pageNum,@RequestParam int pageSize,
            @RequestParam String sortCol,@RequestParam Boolean isAsc){

        return ResponseEntity.ok( employeeService.filter( name, pageNum, pageSize, sortCol, isAsc)) ;

    }



}
