package magd.app_employee.Service.EmployeeServiceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import magd.app_employee.Entity.Departament;
import magd.app_employee.Entity.Employee;
import magd.app_employee.Mapper.EmployeeMapper;
import magd.app_employee.Repository.DepartamentRepository;
import magd.app_employee.Repository.EmployeeRepository;
import magd.app_employee.Service.EmployeeService;
import magd.app_employee.dto.EmployeeRequest;
import magd.app_employee.dto.EmployeeResponse;

@AllArgsConstructor 
@Service 
public class EmployeeServiceImp implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartamentRepository departamentRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeResponse> getAllEmployee() {
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public List<EmployeeResponse> getEmployeesSortedByName() {
        return employeeRepository.findAllByOrderByNameAsc().stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Integer id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toResponse)
                .orElse(null);
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        Employee employee = employeeMapper.toEntity(request);
        employee.setDepartament(findDepartament(request.departament()));
        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    public EmployeeResponse updateEmployee(Integer id, EmployeeRequest employeeRequest) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        employeeMapper.updateEntity(employee, employeeRequest);
        employee.setDepartament(findDepartament(employeeRequest.departament()));
        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    public EmployeeResponse deleteEmployee(Integer id) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    EmployeeResponse response = employeeMapper.toResponse(employee);
                    employeeRepository.delete(employee);
                    return response;
                })
                .orElse(null);
    }

    private Departament findDepartament(Integer id) {
        return departamentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departament not found with id: " + id));
    }
}
