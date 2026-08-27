package com.example.Manager_System.ServiceInterface;

import com.example.Manager_System.DTO.EmployeeResponse;
import com.example.Manager_System.Entity.ManagerEntity;

import java.util.List;

public interface ManagerInterface {
    ManagerEntity saveManager(ManagerEntity manager);

    ManagerEntity getManagerById(Long id);
    public EmployeeResponse fetchEmployeeById(Long employeeId) ;


        List<ManagerEntity> getAllManagers();

    ManagerEntity updateManager(Long id, ManagerEntity manager);

    void deleteManager(Long id);

}
