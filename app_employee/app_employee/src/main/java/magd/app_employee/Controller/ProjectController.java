package magd.app_employee.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import magd.app_employee.Service.ProjectService;
import magd.app_employee.dto.ProjectRequest;
import magd.app_employee.dto.ProjectResponse;




@AllArgsConstructor 
@RequestMapping("/api/project") 
@RestController 
public class ProjectController {
    
    private final ProjectService projectService;


    @GetMapping()    
    public ResponseEntity<List<ProjectResponse>> getAllProjects(){
        var projects = projectService.getAllProjects();
        if(projects.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(projects);
    } 

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> geProjectById(@PathVariable Integer id) {
        var entity = projectService.getProjectById(id);
        if(entity == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping()
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest request) {
        ProjectResponse response = projectService.createProject(request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(@PathVariable Integer id, @Valid @RequestBody ProjectRequest request) {
        ProjectResponse response = projectService.updateProject(id, request);
        return ResponseEntity.ok(response);
    }
    

    @DeleteMapping("/{id}")
    public ResponseEntity<ProjectResponse> deleteProject(@PathVariable Integer id){
        var entity = projectService.getProjectById(id);
        if(entity == null){
            return ResponseEntity.notFound().build();
        }
        projectService.deleteProject(id);
        return ResponseEntity.ok(entity);
    }
}
