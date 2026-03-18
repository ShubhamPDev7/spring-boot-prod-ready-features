package com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.clients;

import com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeClient {

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO getEmployeeById(Long employeeId);

    EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO);

}
