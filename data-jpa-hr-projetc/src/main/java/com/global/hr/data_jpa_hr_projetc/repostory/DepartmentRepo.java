package com.global.hr.data_jpa_hr_projetc.repostory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.global.hr.data_jpa_hr_projetc.entity.Department;
@Repository
public interface DepartmentRepo extends JpaRepository<Department,Long> {

}
