package com.example.Manager_System.Controller;

import com.example.Manager_System.DTO.EmployeeResponse;
import com.example.Manager_System.Entity.ManagerEntity;
import com.example.Manager_System.ServiceInterface.ManagerInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/managers")
public class ManagerController {


    private final ManagerInterface managerInterface;

    // CREATE
    @PostMapping
    public ResponseEntity<ManagerEntity> saveManager(@RequestBody ManagerEntity manager) {
        ManagerEntity saved = managerInterface.saveManager(manager);
        return ResponseEntity.ok(saved);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ManagerEntity> getManagerById(@PathVariable Long id) {
        ManagerEntity manager = managerInterface.getManagerById(id);
        return ResponseEntity.ok(manager);
    }

    // READ ALL
    @GetMapping("/all")
    public ResponseEntity<List<ManagerEntity>> getAllManagers() {
        List<ManagerEntity> managers = managerInterface.getAllManagers();
        return ResponseEntity.ok(managers);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ManagerEntity> updateManager(
            @PathVariable Long id,
            @RequestBody ManagerEntity manager) {

        ManagerEntity updated = managerInterface.updateManager(id, manager);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteManager(@PathVariable Long id) {
        managerInterface.deleteManager(id);
        return ResponseEntity.ok("Manager deleted successfully.");
    }
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<EmployeeResponse> getEmployeeDetails(@PathVariable Long employeeId) {
        // managerInterface should be implemented by ManagerServiceImpl which contains fetchEmployeeById
        EmployeeResponse response = ((com.example.Manager_System.ServiceImplementation.ManagerServiceImpl) managerInterface)
                .fetchEmployeeById(employeeId);
        return ResponseEntity.ok(response);}
}
