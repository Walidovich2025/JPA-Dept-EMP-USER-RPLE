package com.global.hr.data_jpa_hr_projetc.service;

import java.util.List;

import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.global.hr.data_jpa_hr_projetc.entity.Employee;
import com.global.hr.data_jpa_hr_projetc.repostory.EmployeeRepo;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    DepartmentService departmentService;

    public Employee findbyid(Long id){
        return employeeRepo.findById(id).orElseThrow();//retrurn optional
    }

    public Employee insert(Employee emp){

        if(emp.getDepartment()!=null && emp.getDepartment().getId()!=null){
            emp.setDepartment(departmentService.findbyid(emp.getDepartment().getId()));
            //for detadatched problem if object is not founded in presistence context 
            //and i want to get presisted object  

        }
        return employeeRepo.save(emp);
    }
    public Employee update(Employee emp){
        Employee current=employeeRepo.findById(emp.getId()).orElseThrow();
        current.setName(emp.getName());
        current.setSalary(emp.getSalary());
        current.setDepartment(emp.getDepartment());
        return employeeRepo.save(current);
    }

       public List<Employee> findByDepartmentId(Long deptId){
        return employeeRepo.findByDepartment(deptId);
       }


    
     public List<Employee> filter(String name,int pageNum,int pageSize,String sortCol,Boolean isAsc){
        if(name==null || name.isEmpty()||name.isBlank()){
            name=null;
        }
        Pageable page= PageRequest.of(pageNum, pageSize,Sort.by(isAsc?Direction.ASC:Direction.DESC, sortCol));


        return (List<Employee>) employeeRepo.filter( name, page);

    }

        public List <Employee> findByNameAndDepartmentName(String empname,String deptName){
         return employeeRepo.findByNameContainingAndDepartmentNameContaining( empname, deptName);
         }

         public List <Employee> countByNameAndDepartmentName(String empname,String deptName){
         return employeeRepo.countByNameContainingAndDepartmentNameContaining( empname, deptName);
         }
        public List <Employee> deleteByNameAndDepartmentName(String empname,String deptName){
         return employeeRepo.deleteByNameContainingAndDepartmentNameContaining( empname, deptName);
         }




}
