package com.global.hr.data_jpa_hr_projetc.repostory;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.global.hr.data_jpa_hr_projetc.entity.Employee;
@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long>{

     List <Employee> findByNameContainingAndDepartmentNameContaining(String empname,String deptName);
    List <Employee> countByNameContainingAndDepartmentNameContaining(String empname,String deptName);

    @Transactional
    @Modifying
     List <Employee> deleteByNameContainingAndDepartmentNameContaining(String empname,String deptName);


//jpql query
    @Query(value = "select emp from Employee emp where  (:empName is null or emp.name like :empName )")
    Page<Employee> filter(@Param("empName") String name,Pageable pageable);

    List<Employee> findByDepartmentId(Long deptId);

//write it using jpql
@Query(value = "select emp from Employee emp join Department dept on emp.department.id=dept.id where dept.id=:deptId")
    List<Employee> findByDepartment(Long deptId);




}
 