package org.samshi.inventoryntaskmanager.employee.controller;

import org.samshi.inventoryntaskmanager.employee.model.EmployeeModel;
import org.samshi.inventoryntaskmanager.employee.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<EmployeeModel> create(@RequestBody EmployeeModel model) {
        return new ResponseEntity<>(employeeService.createEmployee(model), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeModel>> getAll() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeModel> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeModel> update(@PathVariable Long id, @RequestBody EmployeeModel model) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, model));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
