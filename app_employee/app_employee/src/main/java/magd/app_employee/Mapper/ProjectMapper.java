package magd.app_employee.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import magd.app_employee.Entity.Project;
import magd.app_employee.dto.ProjectRequest;
import magd.app_employee.dto.ProjectResponse;

@Mapper(componentModel = "spring", uses = DepartamentMapper.class)
public interface ProjectMapper {

    @Mapping(target = "projectId", ignore = true)
    @Mapping(target = "departament", ignore = true)
    Project toEntity(ProjectRequest request);

    @Mapping(target = "projectId", ignore = true)
    @Mapping(target = "departament", ignore = true)
    void updateEntity(@MappingTarget Project entity, ProjectRequest request);

    @Mapping(target = "departamentResponse", source = "departament")
    ProjectResponse toResponse(Project entity);
}

/*
Previous manual implementation, kept temporarily for comparison:

@Component
public class ProjectMapper {
    public Project toEntity(ProjectRequest request) {
        Project entity = new Project();
        updateEntity(entity, request);
        return entity;
    }

    public void updateEntity(Project entity, ProjectRequest request) {
        entity.setProjectName(request.projectName());
    }

    public ProjectResponse toResponse(Project entity) {
        DepartamentResponse departamentResponse = null;
        if (entity.getDepartament() != null) {
            departamentResponse = new DepartamentResponse(
                    entity.getDepartament().getDepartamentId(),
                    entity.getDepartament().getDepartamentName());
        }
        return new ProjectResponse(
                entity.getProjectId(),
                entity.getProjectName(),
                departamentResponse);
    }
}
*/
