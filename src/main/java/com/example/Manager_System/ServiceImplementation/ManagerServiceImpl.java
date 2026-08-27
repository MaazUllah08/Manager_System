package com.example.Manager_System.ServiceImplementation;

import com.example.Manager_System.DTO.EmployeeResponse;
import com.example.Manager_System.Entity.ManagerEntity;
import com.example.Manager_System.Exception.ResourceNotFoundException;
import com.example.Manager_System.Feign.EmployeeClient;
import com.example.Manager_System.Repository.ManagerRepository;
import com.example.Manager_System.ServiceInterface.ManagerInterface;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ManagerServiceImpl implements ManagerInterface {

    private final ManagerRepository managerRepository;
    private final EmployeeClient employeeClient;    // Feign client injected


    @Override
    @Transactional
    public ManagerEntity saveManager(ManagerEntity manager) {
        return managerRepository.save(manager);
    }

    @Override
    @Transactional
    public ManagerEntity getManagerById(Long id) {
        return managerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Manager not found with id: " + id));
    }

    @Override
    @Transactional
    public List<ManagerEntity> getAllManagers() {
        return managerRepository.findAll();
    }

    @Override
    @Transactional
    public ManagerEntity updateManager(Long id, ManagerEntity manager) {

        ManagerEntity existing = managerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Manager not found with id: " + id));

        existing.setPosition(manager.getPosition());
        existing.setDepartment(manager.getDepartment());
        existing.setEmployeeCode(manager.getEmployeeCode());
        existing.setRole(manager.getRole());

        return managerRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteManager(Long id) {

        ManagerEntity manager = managerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Manager not found with id: " + id));

        managerRepository.delete(manager);
    }
    public EmployeeResponse fetchEmployeeById(Long employeeId) {
        return employeeClient.getEmployeeById(employeeId);
    }
}
