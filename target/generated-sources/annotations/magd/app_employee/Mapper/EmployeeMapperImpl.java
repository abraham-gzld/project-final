package magd.app_employee.Mapper;

import javax.annotation.processing.Generated;
import magd.app_employee.Entity.Employee;
import magd.app_employee.dto.DepartamentResponse;
import magd.app_employee.dto.EmployeeRequest;
import magd.app_employee.dto.EmployeeResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-02T06:49:24-0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.5 (Eclipse Adoptium)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Autowired
    private DepartamentMapper departamentMapper;

    @Override
    public Employee toEntity(EmployeeRequest request) {
        if ( request == null ) {
            return null;
        }

        Employee employee = new Employee();

        employee.setName( request.name() );
        employee.setEmail( request.email() );
        employee.setPassword( request.password() );
        employee.setPhone( request.phone() );

        return employee;
    }

    @Override
    public void updateEntity(Employee employee, EmployeeRequest request) {
        if ( request == null ) {
            return;
        }

        employee.setName( request.name() );
        employee.setEmail( request.email() );
        employee.setPassword( request.password() );
        employee.setPhone( request.phone() );
    }

    @Override
    public EmployeeResponse toResponse(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        DepartamentResponse departamentResponse = null;
        Integer employeeId = null;
        String name = null;
        String email = null;
        String phone = null;

        departamentResponse = departamentMapper.toResponse( employee.getDepartament() );
        employeeId = employee.getEmployeeId();
        name = employee.getName();
        email = employee.getEmail();
        phone = employee.getPhone();

        EmployeeResponse employeeResponse = new EmployeeResponse( employeeId, name, email, phone, departamentResponse );

        return employeeResponse;
    }
}
