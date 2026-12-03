package magd.app_employee.dto;

public record ProjectResponse(
    Integer projectId,
    String projectName,
    DepartamentResponse departamentResponse
) {
    
}
