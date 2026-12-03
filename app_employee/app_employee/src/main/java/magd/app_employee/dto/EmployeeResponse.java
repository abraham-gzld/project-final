package magd.app_employee.dto;

public record EmployeeResponse(
    Integer employeeId,
    String name,
    String email,
    String phone,
    DepartamentResponse departamentResponse
) {
    
}
