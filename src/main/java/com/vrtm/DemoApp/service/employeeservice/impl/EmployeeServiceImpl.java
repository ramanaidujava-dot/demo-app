package com.vrtm.DemoApp.service.employeeservice.impl;

import com.vrtm.DemoApp.entity.employee.Employee;
import com.vrtm.DemoApp.model.employee.EmployeeDTO;
import com.vrtm.DemoApp.repository.employee.EmployeeRepository;
import com.vrtm.DemoApp.service.employeeservice.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public EmployeeDTO save(EmployeeDTO dto) {
        // converting dto to entity.
        Employee employee = convertDtoToEntity(dto);
        Employee emp = repository.save(employee);
       return convertEntityToDto(emp);
    }

    @Override
    public EmployeeDTO getEmployee(Long id) {
        Optional<Employee> optional = repository.findById(id);
        return optional.map(this::convertEntityToDto).orElseGet(EmployeeDTO::new);
    }

    @Override
    public EmployeeDTO update(EmployeeDTO dto) {
        // converting dto to entity.
        Employee employee = convertDtoToEntity(dto);
        Employee emp = repository.save(employee);
        return convertEntityToDto(emp);
    }

    @Override
    public List<EmployeeDTO> getEmployeeByDept(String dept) {

         List<Employee> list = repository.findByDepartment(dept);
         List<EmployeeDTO> newList = new ArrayList<>();
         list.forEach(e -> {
             newList.add(convertEntityToDto(e));
         });
         return newList;
    }

    private Employee convertDtoToEntity(EmployeeDTO dto){
        Employee emp = new Employee();
        emp.setAge(dto.getAge());
        emp.setCity(dto.getCity());
        emp.setDepartment(dto.getDepartment());
        emp.setEmail(dto.getEmail());
        emp.setMobile(dto.getMobile());
        emp.setId(dto.getId());
        emp.setName(dto.getName());
        emp.setSalary(dto.getSalary());
        return emp;
    }

    private EmployeeDTO convertEntityToDto(Employee emp){
        EmployeeDTO dto = new EmployeeDTO();
        dto.setAge(emp.getAge());
        dto.setCity(emp.getCity());
        dto.setDepartment(emp.getDepartment());
        dto.setEmail(emp.getEmail());
        dto.setMobile(emp.getMobile());
        dto.setId(emp.getId());
        dto.setName(emp.getName());
        dto.setSalary(emp.getSalary());
        return dto;
    }
}
