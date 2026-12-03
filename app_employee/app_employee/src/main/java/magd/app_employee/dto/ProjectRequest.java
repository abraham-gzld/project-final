package magd.app_employee.dto;

import jakarta.validation.constraints.NotNull;

public record ProjectRequest(
    String projectName,
    @NotNull
    Integer departament
) {
    
}
