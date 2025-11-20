package com.vrtm.DemoApp.service.employeeservice;

import com.vrtm.DemoApp.model.employee.EmployeeDTO;

import java.util.List;

public interface EmployeeService {
     EmployeeDTO save(EmployeeDTO dto);

    EmployeeDTO getEmployee(Long id);

    EmployeeDTO update(EmployeeDTO dto);

    List<EmployeeDTO> getEmployeeByDept(String dept);
}
