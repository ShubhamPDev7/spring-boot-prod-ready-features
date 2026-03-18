package com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures;

import com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.clients.EmployeeClient;
import com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.dto.EmployeeDTO;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProdReadyFeaturesApplicationTests {

    @Autowired
    private EmployeeClient employeeClient;

    @Test
    @Order(1)
    void createNewEmployeeTest() {
        EmployeeDTO employeeDTO = new EmployeeDTO(null, "Shubham", "shubham@gmail.com", 22, "USER", 90000.00, LocalDate.of(2026, 1, 1), true);
        EmployeeDTO savedEmployeeDTO = employeeClient.createNewEmployee(employeeDTO);
        System.out.println(savedEmployeeDTO);
    }

    @Test
    @Order(3)
    void getAllEmployeesTest() {
        List<EmployeeDTO> employeeDTOList = employeeClient.getAllEmployees();
        System.out.println(employeeDTOList);
    }

    @Test
    @Order(2)
    void getEmployeeByIdTest() {
        EmployeeDTO employeeDto = employeeClient.getEmployeeById(1L);
        System.out.println(employeeDto);
    }


}
