package com.deutsche.deutsche.controllers;

// Operations
// GET /employees
// POST /employees
// DELETE /employees/{id}

import com.deutsche.deutsche.dto.EmployeeDTO;
import com.deutsche.deutsche.services.EmployeeService;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
// Sets default url
@RequestMapping(path = "/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //    Simple GET
    //    @GetMapping(path = "/employees")
    //    public EmployeeDTO getEmployees() {
    //        // L ==> cuz required type long
    //        return new EmployeeDTO(12L, "Tanvi", LocalDate.of(2024, 1, 1), true);
    //    }

    // GET with "required" data in link
    // @GetMapping(path = "/employees/{id}")
    @GetMapping(path = "/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable("id") Long empoyeeId) {
        // L ==> cuz required type long
        // return new EmployeeDTO(empoyeeId, "Tanvi", LocalDate.of(2024, 1, 1), true);
        return employeeService.getEmployeeById(empoyeeId);
    }

    // GET with "optional" data in link
    // http://localhost:8080/employees?name=tanvi
    // http://localhost:8080/employees?name=tanvi&age=21
//    @GetMapping(path = "/employees")
//    public String getData (@PathParam("name") String name,
//                           @PathParam("age") Integer age) {
//        // L ==> cuz required type long
//        return "Hello " + name + " " + age;
//    }

    // @PostMapping(path = "/employees")
    @PostMapping
    public EmployeeDTO createNewEmployee (@RequestBody EmployeeDTO employeeDTO) {
        return employeeService.createNewEmployee(employeeDTO);
    }
}
