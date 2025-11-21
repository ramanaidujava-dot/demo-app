package com.vrtm.DemoApp.controller.employeecontroller;


import com.vrtm.DemoApp.model.employee.EmployeeDTO;
import com.vrtm.DemoApp.service.employeeservice.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/emp")
public class EmployeeController {

    @Autowired
   private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeDTO> save(@RequestBody EmployeeDTO dto){
          EmployeeDTO responseDto = employeeService.save(dto);
      return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public EmployeeDTO getEmployee(@PathVariable Long id){
         return employeeService.getEmployee(id);
    }

    @PutMapping
    public ResponseEntity<EmployeeDTO> update(@RequestBody EmployeeDTO dto){
        EmployeeDTO responseDto = employeeService.update(dto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

     @GetMapping
     public List<EmployeeDTO> getEmployeeByDept(@RequestParam String dept){
         return employeeService.getEmployeeByDept(dept);
     }


}
