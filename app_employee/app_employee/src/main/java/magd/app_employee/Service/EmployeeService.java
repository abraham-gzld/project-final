package magd.app_employee.Service;

import java.util.List;

import magd.app_employee.dto.EmployeeRequest;
import magd.app_employee.dto.EmployeeResponse;

public interface EmployeeService {
    List<EmployeeResponse> getAllEmployee();
    List<EmployeeResponse> getEmployeesSortedByName();
    EmployeeResponse getEmployeeById(Integer id);
    EmployeeResponse createEmployee(EmployeeRequest employeeRequest);
    EmployeeResponse updateEmployee(Integer id, EmployeeRequest employeeRequest);
    EmployeeResponse deleteEmployee(Integer id);
}
