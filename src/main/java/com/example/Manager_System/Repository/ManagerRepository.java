package com.example.Manager_System.Repository;


import com.example.Manager_System.Entity.ManagerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ManagerRepository  extends JpaRepository<ManagerEntity,Long> {
}
