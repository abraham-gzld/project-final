package magd.app_employee.dto;


import jakarta.validation.constraints.NotBlank;

public record DepartamentRequest(
    @NotBlank
    String departamentName
) {
    
}
