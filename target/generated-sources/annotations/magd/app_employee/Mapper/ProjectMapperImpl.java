package magd.app_employee.Mapper;

import javax.annotation.processing.Generated;
import magd.app_employee.Entity.Project;
import magd.app_employee.dto.DepartamentResponse;
import magd.app_employee.dto.ProjectRequest;
import magd.app_employee.dto.ProjectResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-02T06:49:24-0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.5 (Eclipse Adoptium)"
)
@Component
public class ProjectMapperImpl implements ProjectMapper {

    @Autowired
    private DepartamentMapper departamentMapper;

    @Override
    public Project toEntity(ProjectRequest request) {
        if ( request == null ) {
            return null;
        }

        Project project = new Project();

        project.setProjectName( request.projectName() );

        return project;
    }

    @Override
    public void updateEntity(Project entity, ProjectRequest request) {
        if ( request == null ) {
            return;
        }

        entity.setProjectName( request.projectName() );
    }

    @Override
    public ProjectResponse toResponse(Project entity) {
        if ( entity == null ) {
            return null;
        }

        DepartamentResponse departamentResponse = null;
        Integer projectId = null;
        String projectName = null;

        departamentResponse = departamentMapper.toResponse( entity.getDepartament() );
        projectId = entity.getProjectId();
        projectName = entity.getProjectName();

        ProjectResponse projectResponse = new ProjectResponse( projectId, projectName, departamentResponse );

        return projectResponse;
    }
}
