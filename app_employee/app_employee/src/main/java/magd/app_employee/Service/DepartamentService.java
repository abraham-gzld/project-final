package magd.app_employee.Service;

import java.util.List;

import magd.app_employee.dto.DepartamentRequest;
import magd.app_employee.dto.DepartamentResponse;

public interface DepartamentService {
    List<DepartamentResponse> getAllDepartament();
    DepartamentResponse getDepartamentById(Integer id);
    DepartamentResponse createDepartament(DepartamentRequest departamentRequest);
    DepartamentResponse updateDepartament(Integer id, DepartamentRequest departamentRequest);
    DepartamentResponse deleteDepartament(Integer id);
}
