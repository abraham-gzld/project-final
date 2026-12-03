package magd.app_employee.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import magd.app_employee.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findAllByOrderByNameAsc();
}
