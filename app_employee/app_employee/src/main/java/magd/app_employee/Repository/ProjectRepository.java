package magd.app_employee.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import magd.app_employee.Entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer> {
    
}
