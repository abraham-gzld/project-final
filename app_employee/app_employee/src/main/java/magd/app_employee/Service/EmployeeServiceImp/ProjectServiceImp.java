package magd.app_employee.Service.EmployeeServiceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import magd.app_employee.Entity.Departament;
import magd.app_employee.Entity.Project;
import magd.app_employee.Mapper.ProjectMapper;
import magd.app_employee.Repository.DepartamentRepository;
import magd.app_employee.Repository.ProjectRepository;
import magd.app_employee.Service.ProjectService;
import magd.app_employee.dto.ProjectRequest;
import magd.app_employee.dto.ProjectResponse;

@AllArgsConstructor 
@Service
public class ProjectServiceImp implements  ProjectService{

    private final ProjectRepository projectRepository;
    private final DepartamentRepository departamentRepository;
    private final ProjectMapper projectMapper;

    @Override
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll()
        .stream()
        .map(projectMapper::toResponse)
        .toList();
    }

    @Override
    public ProjectResponse getProjectById(Integer id) {
        return projectRepository.findById(id)
        .map(projectMapper::toResponse)
        .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    @Override
    public ProjectResponse deleteProject(Integer id) {
        return projectRepository.findById(id)
                .map(project -> {
                    ProjectResponse response = projectMapper.toResponse(project);
                    projectRepository.delete(project);
                    return response;
                })
                .orElse(null);
       
    }

    @Override
    public ProjectResponse updateProject(Integer id, ProjectRequest request) {
        var entity = projectRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
        
        projectMapper.updateEntity(entity, request);
        entity.setDepartament(findDepartament(request.departament()));

        return projectMapper.toResponse(projectRepository.save(entity));
    }

    @Override
    public ProjectResponse createProject(ProjectRequest request) {
        Project entity = projectMapper.toEntity(request);
        entity.setDepartament(findDepartament(request.departament()));
        return projectMapper.toResponse(projectRepository.save(entity));
    }

    private Departament findDepartament(Integer id) {
        return departamentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departament not found with id: " + id));
    }
    
}
