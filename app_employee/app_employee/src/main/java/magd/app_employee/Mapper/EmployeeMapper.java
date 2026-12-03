package magd.app_employee.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import magd.app_employee.Entity.Employee;
import magd.app_employee.dto.EmployeeRequest;
import magd.app_employee.dto.EmployeeResponse;

@Mapper(componentModel = "spring", uses = DepartamentMapper.class)
public interface EmployeeMapper {

    @Mapping(target = "employeeId", ignore = true)
    @Mapping(target = "departament", ignore = true)
    Employee toEntity(EmployeeRequest request);

    @Mapping(target = "employeeId", ignore = true)
    @Mapping(target = "departament", ignore = true)
    void updateEntity(@MappingTarget Employee employee, EmployeeRequest request);

    @Mapping(target = "departamentResponse", source = "departament")
    EmployeeResponse toResponse(Employee employee);
}

/*
Previous manual implementation, kept temporarily for comparison:

@Component
public class EmployeeMapper {
    public Employee toEntity(EmployeeRequest request) {
        Employee employee = new Employee();
        updateEntity(employee, request);
        return employee;
    }

    public void updateEntity(Employee employee, EmployeeRequest request) {
        employee.setName(request.name());
        employee.setEmail(request.email());
        employee.setPassword(request.password());
        employee.setPhone(request.phone());
    }

    public EmployeeResponse toResponse(Employee employee) {
        DepartamentResponse departamentResponse = null;
        if (employee.getDepartament() != null) {
            departamentResponse = new DepartamentResponse(
                    employee.getDepartament().getDepartamentId(),
                    employee.getDepartament().getDepartamentName());
        }
        return new EmployeeResponse(
                employee.getEmployeeId(),
                employee.getName(),
                employee.getEmail(),
                employee.getPhone(),
                departamentResponse);
    }
}
*/
