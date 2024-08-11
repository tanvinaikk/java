package com.deutsche.deutsche.services;

import com.deutsche.deutsche.dto.EmployeeDTO;
import com.deutsche.deutsche.entities.EmployeeEntity;
import com.deutsche.deutsche.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    final EmployeeRepository employeeRepository;
    final ModelMapper modelMapper;

    // Constructor
//    public EmployeeService (EmployeeRepository employeeRepository) {
//        this.employeeRepository = employeeRepository;
//    }


    // New Constructor (with model Mapper)
    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    // Returns DTO, thus created entity ==> via repository
    public EmployeeDTO getEmployeeById (Long id) {
        EmployeeEntity employeeEntity = employeeRepository.getById(id);
        // return new EmployeeDTO(employeeEntity.getId(), employeeEntity.getName(), employeeEntity.getDateOfJoining(), employeeEntity.isActive());
        return modelMapper.map(employeeEntity, EmployeeDTO.class);
    }

    public EmployeeDTO createNewEmployee (EmployeeDTO employeeDTO) {
        // EmployeeEntity employeeEntity = employeeRepository.getById(id);
        // return new EmployeeDTO(employeeEntity.getId(), employeeEntity.getName(), employeeEntity.getDateOfJoining(), employeeEntity.isActive());
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);
        return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);
    }

}
