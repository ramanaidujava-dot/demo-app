package com.vrtm.DemoApp.repository.employee;

import com.vrtm.DemoApp.entity.employee.Employee;
import com.vrtm.DemoApp.model.employee.EmployeeDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    // nothing
    // select * from employee where department = :dept
    List<Employee> findByDepartment(String dept);
    List<Employee> findByAge(int age);

}
