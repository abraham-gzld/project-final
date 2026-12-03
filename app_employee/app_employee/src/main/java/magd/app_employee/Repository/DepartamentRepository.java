package magd.app_employee.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import magd.app_employee.Entity.Departament;

public interface DepartamentRepository extends JpaRepository<Departament, Integer>{
    
}
