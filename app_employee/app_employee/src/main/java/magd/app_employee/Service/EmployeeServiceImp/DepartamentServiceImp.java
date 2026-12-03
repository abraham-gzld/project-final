package magd.app_employee.Service.EmployeeServiceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import magd.app_employee.Entity.Departament;
import magd.app_employee.Mapper.DepartamentMapper;
import magd.app_employee.Repository.DepartamentRepository;
import magd.app_employee.Service.DepartamentService;
import magd.app_employee.dto.DepartamentRequest;
import magd.app_employee.dto.DepartamentResponse;

@AllArgsConstructor 
@Service
public class DepartamentServiceImp implements DepartamentService {
    
    private final DepartamentRepository departamentRepository;
    private final DepartamentMapper departamentMapper;

    @Override
    public List<DepartamentResponse> getAllDepartament() {
        return departamentRepository.findAll()
            .stream()
            .map(departamentMapper::toResponse).toList();
    }

    @Override
    public DepartamentResponse getDepartamentById(Integer id) {
        Departament departament = departamentRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Departament not found with id: " + id));

        return departamentMapper.toResponse(departament);
    }

    @Override
    public DepartamentResponse createDepartament(DepartamentRequest request) {
        Departament departament = departamentMapper.toEntity(request);
        return departamentMapper.toResponse(departamentRepository.save(departament));
    }

    @Override
    public DepartamentResponse updateDepartament(Integer id, DepartamentRequest departamentRequest) {
        Departament departament = departamentRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Departament not found with id: " + id));
        departamentMapper.updateEntity(departament, departamentRequest);
        return departamentMapper.toResponse(departamentRepository.save((departament)));
    }

    @Override
    public DepartamentResponse deleteDepartament(Integer id) {
        return departamentRepository.findById(id)
        .map(departament -> {
            DepartamentResponse response = departamentMapper.toResponse(departament);
            departamentRepository.delete(departament);
            return response;
        })
        .orElseThrow(() -> new RuntimeException("Departament not found with id: " + id));
    }

    
}
