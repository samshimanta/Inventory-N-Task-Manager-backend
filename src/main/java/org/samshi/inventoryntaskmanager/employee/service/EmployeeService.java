package org.samshi.inventoryntaskmanager.employee.service;

import org.samshi.inventoryntaskmanager.employee.entity.EmployeeEntity;
import org.samshi.inventoryntaskmanager.employee.model.EmployeeModel;
import org.samshi.inventoryntaskmanager.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeModel createEmployee(EmployeeModel model) {
        EmployeeEntity entity = convertToEntity(model);
        EmployeeEntity savedEntity = repository.save(entity);
        return convertToModel(savedEntity);
    }

    public List<EmployeeModel> getAllEmployees() {
        return repository.findAll().stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    public EmployeeModel getEmployeeById(Long id) {
        EmployeeEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return convertToModel(entity);
    }

    public EmployeeModel updateEmployee(Long id, EmployeeModel model) {
        EmployeeEntity existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        existingEntity.setFirstName(model.getFirstName());
        existingEntity.setLastName(model.getLastName());
        existingEntity.setDesignation(model.getDesignation());
        existingEntity.setJoiningDate(model.getJoiningDate());
        existingEntity.setDepartment(model.getDepartment());

        EmployeeEntity updatedEntity = repository.save(existingEntity);
        return convertToModel(updatedEntity);
    }

    public void deleteEmployee(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
        repository.deleteById(id);
    }


    private EmployeeModel convertToModel(EmployeeEntity entity) {
        return new EmployeeModel(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getDesignation(),
                entity.getJoiningDate(),
                entity.getDepartment()
        );
    }


    private EmployeeEntity convertToEntity(EmployeeModel model) {
        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(model.getId());
        entity.setFirstName(model.getFirstName());
        entity.setLastName(model.getLastName());
        entity.setDesignation(model.getDesignation());
        entity.setJoiningDate(model.getJoiningDate());
        entity.setDepartment(model.getDepartment());
        return entity;
    }
}
