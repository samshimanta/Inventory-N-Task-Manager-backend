package org.samshi.inventoryntaskmanager.employee.repository;

import org.samshi.inventoryntaskmanager.employee.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmployeeRepository  extends JpaRepository<EmployeeEntity, Long> {
}
