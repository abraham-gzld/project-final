package magd.app_employee.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import magd.app_employee.Entity.Departament;
import magd.app_employee.dto.DepartamentRequest;
import magd.app_employee.dto.DepartamentResponse;

@Mapper(componentModel = "spring")
public interface DepartamentMapper {

    DepartamentResponse toResponse(Departament departament);

    @Mapping(target = "departamentId", ignore = true)
    Departament toEntity(DepartamentRequest request);

    @Mapping(target = "departamentId", ignore = true)
    void updateEntity(@MappingTarget Departament departament, DepartamentRequest request);
}

/*
Previous manual implementation, kept temporarily for comparison:

@Component
public class DepartamentMapper {
    public DepartamentResponse toResponse(Departament departament) {
        return new DepartamentResponse(
                departament.getDepartamentId(),
                departament.getDepartamentName());
    }

    public Departament toEntity(DepartamentRequest request) {
        Departament departament = new Departament();
        updateEntity(departament, request);
        return departament;
    }

    public void updateEntity(Departament departament, DepartamentRequest request) {
        departament.setDepartamentName(request.departamentName());
    }
}
*/
