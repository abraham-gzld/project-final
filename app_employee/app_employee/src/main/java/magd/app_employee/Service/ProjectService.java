package magd.app_employee.Service;

import java.util.List;

import magd.app_employee.dto.ProjectRequest;
import magd.app_employee.dto.ProjectResponse;

public interface ProjectService {
    List<ProjectResponse> getAllProjects();
    ProjectResponse createProject(ProjectRequest request);
    ProjectResponse getProjectById(Integer id);
    ProjectResponse deleteProject(Integer id);
    ProjectResponse updateProject(Integer id, ProjectRequest request);
}
