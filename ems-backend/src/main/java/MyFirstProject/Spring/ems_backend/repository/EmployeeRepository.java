package MyFirstProject.Spring.ems_backend.repository;

import MyFirstProject.Spring.ems_backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

//EmployeeRepository consist of Crud operations to apply on entities

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
